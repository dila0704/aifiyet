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
        TarifUreticiService servis = new TarifUreticiService();
        List<String> bosMalzemeListesi = new ArrayList<>();

        AiRecipeResponseDto sonuc = servis.malzemelerdenTarifUret(bosMalzemeListesi);

        assertNotNull(sonuc, "Servis null dönmemelidir!");
        assertEquals(BEKLENEN_HATA, sonuc.getHata(), "Boş liste verildiğinde sistem uyarı vermelidir!");
    }

    @Test
    public void malzemelerNullVerildiginde_HataMesajiDonmeli() {
        TarifUreticiService servis = new TarifUreticiService();

        AiRecipeResponseDto sonuc = servis.malzemelerdenTarifUret(null);

        assertNotNull(sonuc, "Servis null dönmemelidir!");
        assertEquals(BEKLENEN_HATA, sonuc.getHata(), "Null değer verildiğinde sistem uyarı vermelidir!");
    }
}
