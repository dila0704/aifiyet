package com.yzdtvbts.backend;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GeminiApiTest {
    public static void main(String[] args) {
        String apiKey = System.getenv("GEMINI_API_KEY");

        if (apiKey == null || apiKey.isEmpty()) {
            System.err.println("HATA: GEMINI_API_KEY ortam değişkeni bulunamadı!");
            System.err.println("Lütfen IDE'nizin Run Configurations ayarlarından değişkeni ekleyin.");
            return;
        }

        String apiUrl = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + apiKey;

        String jsonPayload = "{\"contents\":[{\"parts\":[{\"text\":\"Merhaba, sisteme başarıyla bağlandım mı? Bana Türkçe ve çok kısa cevap ver.\"}]}]}";

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(apiUrl))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                    .build();

            System.out.println("Yapay zekaya istek gönderiliyor, lütfen bekleyin...");

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if(response.statusCode() == 200) {
                System.out.println("\nBAŞARILI! API'den Gelen Yanıt:");
                System.out.println(response.body());
            } else {
                System.out.println("Bağlantı kuruldu ama bir hata döndü. Durum Kodu: " + response.statusCode());
                System.out.println("Hata Detayı: " + response.body());
            }

        } catch (Exception e) {
            System.out.println("Sistemsel bir hata oluştu: " + e.getMessage());
        }
    }
}
