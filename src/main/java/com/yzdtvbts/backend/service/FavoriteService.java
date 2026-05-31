package com.yzdtvbts.backend.service;

import com.yzdtvbts.backend.dto.AiRecipeResponseDto;
import com.yzdtvbts.backend.entity.Kullanici;
import com.yzdtvbts.backend.entity.Recipe;
import com.yzdtvbts.backend.exception.ApiException;
import com.yzdtvbts.backend.repository.KullaniciRepository;
import com.yzdtvbts.backend.repository.RecipeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FavoriteService {

    private final KullaniciRepository kullaniciRepository;
    private final RecipeRepository recipeRepository;

    public FavoriteService(KullaniciRepository kullaniciRepository, RecipeRepository recipeRepository) {
        this.kullaniciRepository = kullaniciRepository;
        this.recipeRepository = recipeRepository;
    }

    @Transactional
    public List<Recipe> getUserFavorites(Long userId) {
        Kullanici kullanici = getUser(userId);
        // Lazy koleksiyonu transaction içinde başlat
        kullanici.getFavoriTarifler().size();
        return kullanici.getFavoriTarifler();
    }

    @Transactional
    public void addFavorite(Long userId, AiRecipeResponseDto dto) {
        Kullanici kullanici = getUser(userId);

        Recipe recipe = new Recipe();
        recipe.setAd(dto.getYemekAdi());

        try {
            if (dto.getHazirlikSuresi() != null) {
                recipe.setSureDk(Integer.parseInt(dto.getHazirlikSuresi().replaceAll("[^0-9]", "")));
            } else {
                recipe.setSureDk(0);
            }
        } catch (Exception e) {
            recipe.setSureDk(0);
        }

        if (dto.getBesinDegerleri() != null) {
            recipe.setKalori(dto.getBesinDegerleri().getKalori());
            recipe.setProtein(dto.getBesinDegerleri().getProtein());
            recipe.setKarbonhidrat(dto.getBesinDegerleri().getKarbonhidrat());
            recipe.setYag(dto.getBesinDegerleri().getYag());
        }

        recipe.setMalzemelerListesi(dto.getKullanilanMalzemeler());
        recipe.setAdimAdimTarif(dto.getAdimAdimTarif());

        // Önce tarifi kaydet
        recipe = recipeRepository.save(recipe);

        // Kullanıcının favorilerine ekle
        kullanici.getFavoriTarifler().add(recipe);
        kullaniciRepository.save(kullanici);
    }

    @Transactional
    public void removeFavorite(Long userId, Long recipeId) {
        Kullanici kullanici = getUser(userId);
        kullanici.getFavoriTarifler().removeIf(r -> r.getId().equals(recipeId));
        kullaniciRepository.save(kullanici);
    }

    private Kullanici getUser(Long userId) {
        if (userId == null) {
            throw ApiException.badRequest("Kullanıcı kimliği belirtilmedi.");
        }
        return kullaniciRepository.findById(userId)
                .orElseThrow(() -> ApiException.notFound("Kullanıcı bulunamadı."));
    }
}
