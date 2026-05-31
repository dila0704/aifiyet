package com.yzdtvbts.backend.dto;

public class LoginRequestDto {

    private String eposta;
    private String sifre;

    public String getEposta() { return eposta; }
    public void setEposta(String eposta) { this.eposta = eposta; }

    public String getSifre() { return sifre; }
    public void setSifre(String sifre) { this.sifre = sifre; }
}
