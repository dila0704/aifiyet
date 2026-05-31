package com.yzdtvbts.backend.service;

import com.yzdtvbts.backend.dto.AiRecipeResponseDto;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class TarifUreticiServiceTest {

    private static final String BEKLENEN_HATA = "Lütfen en az bir malzeme giriniz.";

    @Test
    public void malzemelerBosVerildiginde_HataMesajiDonmeli() {
        // 1. Arrange (Hazırlık)
        TarifUreticiService servis = new TarifUreticiService();
        List<String> bosMalzemeListesi = new ArrayList<>(); // İçi boş bir liste

        // 2. Act (Eylem)
        AiRecipeResponseDto sonuc = servis.malzemelerdenTarifUret(bosMalzemeListesi);

        // 3. Assert (Doğrulama)
        assertNotNull(sonuc, "Servis null dönmemelidir!");
        assertEquals(BEKLENEN_HATA, sonuc.getHata(), "Boş liste verildiğinde sistem uyarı vermelidir!");
    }

    @Test
    public void malzemelerNullVerildiginde_HataMesajiDonmeli() {
        // 1. Arrange (Hazırlık)
        TarifUreticiService servis = new TarifUreticiService();

        // 2. Act (Eylem)
        AiRecipeResponseDto sonuc = servis.malzemelerdenTarifUret(null);

        // 3. Assert (Doğrulama)
        assertNotNull(sonuc, "Servis null dönmemelidir!");
        assertEquals(BEKLENEN_HATA, sonuc.getHata(), "Null değer verildiğinde sistem uyarı vermelidir!");
    }
}
