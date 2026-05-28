package com.yzdtvbts.backend.dto;

import java.util.List;

public class AiRecipeResponseDto {

    private String yemekAdi;
    private List<String> kullanilanMalzemeler;
    private List<String> adimAdimTarif;
    private String hazirlikSuresi;
    private BesinDegerleri besinDegerleri;
    private String hata; // Yapay zeka hata döndürürse diye

    public String getYemekAdi() { return yemekAdi; }
    public void setYemekAdi(String yemekAdi) { this.yemekAdi = yemekAdi; }

    public List<String> getKullanilanMalzemeler() { return kullanilanMalzemeler; }
    public void setKullanilanMalzemeler(List<String> kullanilanMalzemeler) { this.kullanilanMalzemeler = kullanilanMalzemeler; }

    public List<String> getAdimAdimTarif() { return adimAdimTarif; }
    public void setAdimAdimTarif(List<String> adimAdimTarif) { this.adimAdimTarif = adimAdimTarif; }

    public String getHazirlikSuresi() { return hazirlikSuresi; }
    public void setHazirlikSuresi(String hazirlikSuresi) { this.hazirlikSuresi = hazirlikSuresi; }

    public BesinDegerleri getBesinDegerleri() { return besinDegerleri; }
    public void setBesinDegerleri(BesinDegerleri besinDegerleri) { this.besinDegerleri = besinDegerleri; }

    public String getHata() { return hata; }
    public void setHata(String hata) { this.hata = hata; }

    public static class BesinDegerleri {
        private String kalori;
        private String protein;
        private String karbonhidrat;
        private String yag;

        public String getKalori() { return kalori; }
        public void setKalori(String kalori) { this.kalori = kalori; }

        public String getProtein() { return protein; }
        public void setProtein(String protein) { this.protein = protein; }

        public String getKarbonhidrat() { return karbonhidrat; }
        public void setKarbonhidrat(String karbonhidrat) { this.karbonhidrat = karbonhidrat; }

        public String getYag() { return yag; }
        public void setYag(String yag) { this.yag = yag; }
    }
}