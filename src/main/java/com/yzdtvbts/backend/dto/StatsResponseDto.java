package com.yzdtvbts.backend.dto;

public class StatsResponseDto {
    private long toplamTarif;
    private String enCokKullanilanMalzeme;

    // --- GETTER VE SETTER METOTLARI ---

    public long getToplamTarif() {
        return toplamTarif;
    }

    public void setToplamTarif(long toplamTarif) {
        this.toplamTarif = toplamTarif;
    }

    public String getEnCokKullanilanMalzeme() {
        return enCokKullanilanMalzeme;
    }

    public void setEnCokKullanilanMalzeme(String enCokKullanilanMalzeme) {
        this.enCokKullanilanMalzeme = enCokKullanilanMalzeme;
    }
}