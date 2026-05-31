package com.yzdtvbts.backend.dto;

public class RegisterRequestDto {

    private String ad;
    private String eposta;
    private String sifre;

    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }

    public String getEposta() { return eposta; }
    public void setEposta(String eposta) { this.eposta = eposta; }

    public String getSifre() { return sifre; }
    public void setSifre(String sifre) { this.sifre = sifre; }
}
