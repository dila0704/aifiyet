package com.yzdtvbts.backend.service;

import com.yzdtvbts.backend.dto.AiRecipeResponseDto;
import com.yzdtvbts.backend.entity.Kullanici;
import com.yzdtvbts.backend.entity.Recipe;
import com.yzdtvbts.backend.repository.KullaniciRepository;
import com.yzdtvbts.backend.repository.RecipeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FavoriteService {

    private final KullaniciRepository kullaniciRepository;
    private final RecipeRepository recipeRepository;

    public FavoriteService(KullaniciRepository kullaniciRepository, RecipeRepository recipeRepository) {
        this.kullaniciRepository = kullaniciRepository;
        this.recipeRepository = recipeRepository;
    }

    public List<Recipe> getUserFavorites(Long userId) {
        Kullanici kullanici = getOrCreateTestUser();
        return kullanici.getFavoriTarifler();
    }

    public void addFavorite(Long userId, AiRecipeResponseDto dto) {
        Kullanici kullanici = getOrCreateTestUser();
        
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
            recipe.setKalori(String.valueOf(dto.getBesinDegerleri().getKalori()));
            recipe.setProtein(String.valueOf(dto.getBesinDegerleri().getProtein()));
            recipe.setKarbonhidrat(String.valueOf(dto.getBesinDegerleri().getKarbonhidrat()));
            recipe.setYag(String.valueOf(dto.getBesinDegerleri().getYag()));
        }

        recipe.setMalzemelerListesi(dto.getKullanilanMalzemeler());
        recipe.setAdimAdimTarif(dto.getAdimAdimTarif());

        // Save recipe first
        recipe = recipeRepository.save(recipe);

        // Add to user favorites
        kullanici.getFavoriTarifler().add(recipe);
        kullaniciRepository.save(kullanici);
    }

    public void removeFavorite(Long userId, Long recipeId) {
        Kullanici kullanici = getOrCreateTestUser();
        kullanici.getFavoriTarifler().removeIf(r -> r.getId().equals(recipeId));
        kullaniciRepository.save(kullanici);
    }

    private Kullanici getOrCreateTestUser() {
        List<Kullanici> users = kullaniciRepository.findAll();
        if (!users.isEmpty()) {
            return users.get(0);
        }
        Kullanici newKullanici = new Kullanici();
        newKullanici.setAd("Test Kullanıcısı");
        newKullanici.setEposta("test_" + System.currentTimeMillis() + "@test.com");
        newKullanici.setSifre("1234");
        return kullaniciRepository.save(newKullanici);
    }
}
