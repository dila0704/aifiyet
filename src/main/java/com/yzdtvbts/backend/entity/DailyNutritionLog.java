package com.yzdtvbts.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "daily_nutrition_logs")
public class DailyNutritionLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "kullanici_id", nullable = false)
    private Kullanici kullanici;

    @Column(nullable = false)
    private LocalDate tarih;

    private String ogunTipi; // Kahvaltı, Öğle, Akşam, Ara Öğün

    @ManyToOne
    @JoinColumn(name = "recipe_id")
    private Recipe tuketilenTarif;

    private int alinanKalori;
    private double alinanProtein;
    private double alinanKarbonhidrat;
    private double alinanYag;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Kullanici getKullanici() { return kullanici; }
    public void setKullanici(Kullanici kullanici) { this.kullanici = kullanici; }

    public LocalDate getTarih() { return tarih; }
    public void setTarih(LocalDate tarih) { this.tarih = tarih; }

    public String getOgunTipi() { return ogunTipi; }
    public void setOgunTipi(String ogunTipi) { this.ogunTipi = ogunTipi; }

    public Recipe getTuketilenTarif() { return tuketilenTarif; }
    public void setTuketilenTarif(Recipe tuketilenTarif) { this.tuketilenTarif = tuketilenTarif; }

    public int getAlinanKalori() { return alinanKalori; }
    public void setAlinanKalori(int alinanKalori) { this.alinanKalori = alinanKalori; }

    public double getAlinanProtein() { return alinanProtein; }
    public void setAlinanProtein(double alinanProtein) { this.alinanProtein = alinanProtein; }

    public double getAlinanKarbonhidrat() { return alinanKarbonhidrat; }
    public void setAlinanKarbonhidrat(double alinanKarbonhidrat) { this.alinanKarbonhidrat = alinanKarbonhidrat; }

    public double getAlinanYag() { return alinanYag; }
    public void setAlinanYag(double alinanYag) { this.alinanYag = alinanYag; }
}
