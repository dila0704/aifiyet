package com.yzdtvbts.backend.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yzdtvbts.backend.dto.AiRecipeResponseDto;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

@Service
public class TarifUreticiService {

    @org.springframework.beans.factory.annotation.Value("${gemini.api.key}")
    private String API_KEY;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public AiRecipeResponseDto malzemelerdenTarifUret(List<String> malzemeler) {
        String API_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + API_KEY;
        AiRecipeResponseDto responseDto = new AiRecipeResponseDto();

        if (malzemeler == null || malzemeler.isEmpty()) {
            responseDto.setHata("Lütfen en az bir malzeme giriniz.");
            return responseDto;
        }

        if (API_KEY == null || API_KEY.isEmpty() || API_KEY.contains("BURAYA_ANAHTARINIZI")) {
            responseDto.setHata("Hata: API anahtarı ayarlanmamış! Lütfen src/main/resources/application.properties dosyasına girip gemini.api.key karşısına kendi Gemini anahtarınızı yapıştırın.");
            return responseDto;
        }

        String promptText = promptHazirla(malzemeler);
        String safePrompt = promptText.replace("\"", "\\\"").replace("\n", " ").replace("\r", "");
        String jsonPayload = "{\"contents\":[{\"parts\":[{\"text\":\"" + safePrompt + "\"}]}]}";

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL))
                    .header("Content-Type", "application/json; charset=utf-8")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                JsonNode rootNode = objectMapper.readTree(response.body());
                JsonNode textNode = rootNode.path("candidates").path(0).path("content").path("parts").path(0).path("text");

                if (!textNode.isMissingNode()) {
                    String aiResponseText = textNode.asText();
                    
                    // Gemini bazen cevabı markdown kodu ```json ... ``` içinde döner, bunları temizleyelim
                    aiResponseText = aiResponseText.replaceAll("(?s)```json(.*?)```", "$1").trim();
                    
                    try {
                        return objectMapper.readValue(aiResponseText, AiRecipeResponseDto.class);
                    } catch (Exception parseEx) {
                        responseDto.setHata("Hata: Yapay zeka JSON formatında geçerli bir yanıt dönmedi: " + aiResponseText);
                        return responseDto;
                    }
                } else {
                    responseDto.setHata("Hata: Yapay zeka yanıtından tarif metni süzülemedi.");
                    return responseDto;
                }
            } else {
                responseDto.setHata("HATA KODU: " + response.statusCode() + " - HATA DETAYI: " + response.body());
                return responseDto;
            }
        } catch (Exception e) {
            responseDto.setHata("Sistem Hatası: " + e.getMessage());
            return responseDto;
        }
    }

    private String promptHazirla(List<String> malzemeler) {
        String malzemeListesi = String.join(", ", malzemeler);

        return "Sen usta bir aşçısın ve uzman bir diyetisyensin. Kullanıcının elinde şu malzemeler var: " + malzemeListesi + ". " +
                "GÜVENLİK KONTROLÜ: Lütfen öncelikle bu malzemeleri kontrol et. Eğer içlerinde 'taş', 'plastik', 'zehir', 'cam', 'araba lastiği' gibi yenilemeyen, tehlikeli veya gıda dışı anlamsız maddeler varsa KESİNLİKLE tarif üretme. Bu durumda SADECE aşağıdaki JSON formatında hata mesajı ver:\n" +
                "{\n" +
                "  \"hata\": \"Güvenlik İhlali: Lütfen sadece yenilebilir geçerli gıda malzemeleri giriniz.\"\n" +
                "}\n\n" +
                "Eğer tüm malzemeler geçerli gıdalarsa, sadece bu malzemeleri kullanarak pratik bir yemek tarifi ver ve tarifin 1 porsiyonu için tahmini kalori ve makro değerlerini hesapla. " +
                "Cevabını SADECE aşağıdaki JSON formatında ver, başına veya sonuna (```json vs dahil) asla başka bir açıklama ekleme:\n" +
                "{\n" +
                "  \"yemekAdi\": \"Yemeğin İsmi\",\n" +
                "  \"hazirlikSuresi\": \"Kaç dakika sürdüğü (Örn: 25 Dk)\",\n" +
                "  \"kullanilanMalzemeler\": [\"malzeme1\", \"malzeme2\"],\n" +
                "  \"adimAdimTarif\": [\"1. adım\", \"2. adım\"],\n" +
                "  \"besinDegerleri\": {\n" +
                "    \"kalori\": \"kcal cinsinden\",\n" +
                "    \"protein\": \"gram cinsinden\",\n" +
                "    \"karbonhidrat\": \"gram cinsinden\",\n" +
                "    \"yag\": \"gram cinsinden\"\n" +
                "  }\n" +
                "}";
    }
}