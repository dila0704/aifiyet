package com.yzdtvbts.backend.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "recipes")
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ad;
    private String hazirlanis;
    private int sureDk;

    @ManyToMany(mappedBy = "favoriTarifler")
    @com.fasterxml.jackson.annotation.JsonIgnore
    private List<Kullanici> favorileyenKullanicilar;

    // YENİ EKLENEN KISIM: Tarif ile Malzeme arasındaki bağlantı
    @ManyToMany
    @JoinTable(
            name = "recipe_ingredients", // Ara tablomuzun adı
            joinColumns = @JoinColumn(name = "recipe_id"),
            inverseJoinColumns = @JoinColumn(name = "ingredient_id")
    )
    private List<Ingredient> malzemeler;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "recipe_ai_ingredients", joinColumns = @JoinColumn(name = "recipe_id"))
    @Column(name = "ingredient_desc", length = 500)
    private List<String> malzemelerListesi;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "recipe_ai_instructions", joinColumns = @JoinColumn(name = "recipe_id"))
    @Column(name = "instruction_step", length = 1000)
    private List<String> adimAdimTarif;

    private String kalori;
    private String protein;
    private String karbonhidrat;
    private String yag;

    // --- GETTER VE SETTER METOTLARI ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }

    public String getHazirlanis() { return hazirlanis; }
    public void setHazirlanis(String hazirlanis) { this.hazirlanis = hazirlanis; }

    public int getSureDk() { return sureDk; }
    public void setSureDk(int sureDk) { this.sureDk = sureDk; }

    public String getKalori() { return kalori; }
    public void setKalori(String kalori) { this.kalori = kalori; }

    public String getProtein() { return protein; }
    public void setProtein(String protein) { this.protein = protein; }

    public String getKarbonhidrat() { return karbonhidrat; }
    public void setKarbonhidrat(String karbonhidrat) { this.karbonhidrat = karbonhidrat; }

    public String getYag() { return yag; }
    public void setYag(String yag) { this.yag = yag; }

    public List<Kullanici> getFavorileyenKullanicilar() { return favorileyenKullanicilar; }
    public void setFavorileyenKullanicilar(List<Kullanici> favorileyenKullanicilar) { this.favorileyenKullanicilar = favorileyenKullanicilar; }

    public List<Ingredient> getMalzemeler() { return malzemeler; }
    public void setMalzemeler(List<Ingredient> malzemeler) { this.malzemeler = malzemeler; }

    public List<String> getMalzemelerListesi() { return malzemelerListesi; }
    public void setMalzemelerListesi(List<String> malzemelerListesi) { this.malzemelerListesi = malzemelerListesi; }

    public List<String> getAdimAdimTarif() { return adimAdimTarif; }
    public void setAdimAdimTarif(List<String> adimAdimTarif) { this.adimAdimTarif = adimAdimTarif; }
}