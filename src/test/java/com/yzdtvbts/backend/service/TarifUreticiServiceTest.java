package com.yzdtvbts.backend.service;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TarifUreticiServiceTest {

    @Test
    public void malzemelerBosVerildiginde_HataMesajiDonmeli() {
        // 1. Arrange (Hazırlık)
        TarifUreticiService servis = new TarifUreticiService();
        List<String> bosMalzemeListesi = new ArrayList<>(); // İçi boş bir liste
        String beklenenCevap = "Lütfen en az bir malzeme giriniz.";

        // 2. Act (Eylem)
        String gerceklesenCevap = servis.malzemelerdenTarifUret(bosMalzemeListesi);

        // 3. Assert (Doğrulama)
        assertEquals(beklenenCevap, gerceklesenCevap, "Boş liste verildiğinde sistem uyarı vermelidir!");
    }

    @Test
    public void malzemelerNullVerildiginde_HataMesajiDonmeli() {
        // 1. Arrange (Hazırlık)
        TarifUreticiService servis = new TarifUreticiService();
        String beklenenCevap = "Lütfen en az bir malzeme giriniz.";

        // 2. Act (Eylem)
        String gerceklesenCevap = servis.malzemelerdenTarifUret(null);

        // 3. Assert (Doğrulama)
        assertEquals(beklenenCevap, gerceklesenCevap, "Null değer verildiğinde sistem uyarı vermelidir!");
    }
}