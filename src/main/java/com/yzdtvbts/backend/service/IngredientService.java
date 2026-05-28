package com.yzdtvbts.backend.service;

import com.yzdtvbts.backend.dto.IngredientDto;
import com.yzdtvbts.backend.entity.Ingredient;
import com.yzdtvbts.backend.repository.IngredientRepository;
import org.springframework.stereotype.Service;

@Service
public class IngredientService {

    private final IngredientRepository ingredientRepository;

    public IngredientService(IngredientRepository ingredientRepository) {
        this.ingredientRepository = ingredientRepository;
    }

    public Ingredient createIngredient(IngredientDto ingredientDto) {
        Ingredient ingredient = new Ingredient();
        ingredient.setName(ingredientDto.getName());
        ingredient.setCategory(ingredientDto.getCategory());
        ingredient.setStorage(ingredientDto.getStorage());
        ingredient.setAmount(ingredientDto.getAmount());
        ingredient.setUnit(ingredientDto.getUnit());
        ingredient.setExpiryDate(ingredientDto.getExpiryDate());
        ingredient.setTags(ingredientDto.getTags());

        return ingredientRepository.save(ingredient);
    }

    public java.util.List<Ingredient> getAllIngredients() {
        return ingredientRepository.findAll();
    }

    public void deleteIngredient(Long id) {
        ingredientRepository.deleteById(id);
    }
}