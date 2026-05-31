package com.yzdtvbts.backend.dto;

import com.yzdtvbts.backend.entity.Kullanici;

/**
 * Kullanıcı bilgisini istemciye dönerken şifre gibi hassas alanları dışarıda bırakır.
 */
public class UserResponseDto {

    private Long id;
    private String ad;
    private String eposta;

    public UserResponseDto() {
    }

    public UserResponseDto(Kullanici kullanici) {
        this.id = kullanici.getId();
        this.ad = kullanici.getAd();
        this.eposta = kullanici.getEposta();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }

    public String getEposta() { return eposta; }
    public void setEposta(String eposta) { this.eposta = eposta; }
}
