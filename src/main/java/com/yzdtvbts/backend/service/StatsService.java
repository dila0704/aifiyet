package com.yzdtvbts.backend.service;

import com.yzdtvbts.backend.dto.StatsResponseDto;
import com.yzdtvbts.backend.entity.Ingredient;
import com.yzdtvbts.backend.repository.IngredientRepository;
import com.yzdtvbts.backend.repository.RecipeRepository;
import org.springframework.stereotype.Service;

@Service
public class StatsService {

    private final RecipeRepository recipeRepository;
    private final IngredientRepository ingredientRepository;

    // Dependency Injection
    public StatsService(RecipeRepository recipeRepository, IngredientRepository ingredientRepository) {
        this.recipeRepository = recipeRepository;
        this.ingredientRepository = ingredientRepository;
    }

    public StatsResponseDto getIstatistikler() {
        // 1. Toplam tarif sayısını hazır metotla çek
        long totalRecipes = recipeRepository.count();

        // 2. En çok kullanılan malzemeyi özel SQL sorgumuzla çek
        Ingredient topIngredient = ingredientRepository.findEnCokKullanilanMalzeme();

        // 3. Verileri DTO paketine doldur
        StatsResponseDto dto = new StatsResponseDto();
        dto.setToplamTarif(totalRecipes);

        if (topIngredient != null) {
            dto.setEnCokKullanilanMalzeme(topIngredient.getName());
        } else {
            dto.setEnCokKullanilanMalzeme("Henüz malzeme kullanılmadı");
        }

        return dto;
    }
}