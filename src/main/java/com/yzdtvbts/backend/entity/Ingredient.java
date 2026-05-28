package com.yzdtvbts.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "ingredients")
public class Ingredient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;
    
    private String category;
    private String storage;
    private Double amount;
    private String unit;
    private String expiryDate;
    private String tags;

    // Boş Constructor (JPA için zorunlu)
    public Ingredient() {
    }

    // Dolu Constructor
    public Ingredient(String name) {
        this.name = name;
    }

    // Getter ve Setter metotları
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getStorage() { return storage; }
    public void setStorage(String storage) { this.storage = storage; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public String getExpiryDate() { return expiryDate; }
    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }

    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }
}