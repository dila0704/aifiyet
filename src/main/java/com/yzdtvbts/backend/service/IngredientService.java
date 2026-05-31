package com.yzdtvbts.backend.service;

import com.yzdtvbts.backend.dto.IngredientDto;
import com.yzdtvbts.backend.entity.Ingredient;
import com.yzdtvbts.backend.entity.Kullanici;
import com.yzdtvbts.backend.exception.ApiException;
import com.yzdtvbts.backend.repository.IngredientRepository;
import com.yzdtvbts.backend.repository.KullaniciRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngredientService {

    private final IngredientRepository ingredientRepository;
    private final KullaniciRepository kullaniciRepository;

    public IngredientService(IngredientRepository ingredientRepository, KullaniciRepository kullaniciRepository) {
        this.ingredientRepository = ingredientRepository;
        this.kullaniciRepository = kullaniciRepository;
    }

    public Ingredient createIngredient(IngredientDto ingredientDto, Long userId) {
        Kullanici kullanici = getUser(userId);

        Ingredient ingredient = new Ingredient();
        ingredient.setName(ingredientDto.getName());
        ingredient.setCategory(ingredientDto.getCategory());
        ingredient.setStorage(ingredientDto.getStorage());
        ingredient.setAmount(ingredientDto.getAmount());
        ingredient.setUnit(ingredientDto.getUnit());
        ingredient.setExpiryDate(ingredientDto.getExpiryDate());
        ingredient.setTags(ingredientDto.getTags());
        ingredient.setKullanici(kullanici);

        return ingredientRepository.save(ingredient);
    }

    public List<Ingredient> getIngredients(Long userId) {
        return ingredientRepository.findByKullaniciIdOrderByIdDesc(userId);
    }

    public void deleteIngredient(Long id, Long userId) {
        Ingredient ingredient = ingredientRepository.findById(id)
                .orElseThrow(() -> ApiException.notFound("Malzeme bulunamadı."));

        // Kullanıcı yalnızca kendi malzemesini silebilir
        if (ingredient.getKullanici() == null || !ingredient.getKullanici().getId().equals(userId)) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Bu malzemeyi silme yetkiniz yok.");
        }
        ingredientRepository.delete(ingredient);
    }

    private Kullanici getUser(Long userId) {
        if (userId == null) {
            throw ApiException.badRequest("Kullanıcı kimliği belirtilmedi.");
        }
        return kullaniciRepository.findById(userId)
                .orElseThrow(() -> ApiException.notFound("Kullanıcı bulunamadı."));
    }
}
