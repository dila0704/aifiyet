package com.yzdtvbts.backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "kullanicilar")
public class Kullanici {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String ad;

    @Column(nullable = false, unique = true)
    private String eposta;

    @Column(nullable = false)
    @JsonIgnore
    private String sifre;

    @ManyToMany
    @JoinTable(
            name = "kullanici_favori_tarifler",
            joinColumns = @JoinColumn(name = "kullanici_id"),
            inverseJoinColumns = @JoinColumn(name = "tarif_id")
    )
    private List<Recipe> favoriTarifler = new ArrayList<>();


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }

    public String getEposta() { return eposta; }
    public void setEposta(String eposta) { this.eposta = eposta; }

    public String getSifre() { return sifre; }
    public void setSifre(String sifre) { this.sifre = sifre; }

    public List<Recipe> getFavoriTarifler() { return favoriTarifler; }
    public void setFavoriTarifler(List<Recipe> favoriTarifler) { this.favoriTarifler = favoriTarifler; }
}