package com.yzdtvbts.backend.service;

import com.yzdtvbts.backend.entity.Kullanici;
import com.yzdtvbts.backend.entity.Recipe;
import com.yzdtvbts.backend.repository.KullaniciRepository;
import com.yzdtvbts.backend.repository.RecipeRepository;
import org.springframework.stereotype.Service;

@Service
public class FavoriTarifService {

    private final KullaniciRepository kullaniciRepository;
    private final RecipeRepository recipeRepository;

    public FavoriTarifService(KullaniciRepository kullaniciRepository, RecipeRepository recipeRepository) {
        this.kullaniciRepository = kullaniciRepository;
        this.recipeRepository = recipeRepository;
    }

    public void favoriyeEkle(Long kullaniciId, Long tarifId) {
        Kullanici kullanici = kullaniciRepository.findById(kullaniciId)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı!"));

        Recipe tarif = recipeRepository.findById(tarifId)
                .orElseThrow(() -> new RuntimeException("Tarif bulunamadı!"));

        if (!kullanici.getFavoriTarifler().contains(tarif)) {
            kullanici.getFavoriTarifler().add(tarif);
            kullaniciRepository.save(kullanici);
        }
    }

    public void favoridenCikar(Long kullaniciId, Long tarifId) {
        Kullanici kullanici = kullaniciRepository.findById(kullaniciId)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı!"));

        Recipe tarif = recipeRepository.findById(tarifId)
                .orElseThrow(() -> new RuntimeException("Tarif bulunamadı!"));

        if (kullanici.getFavoriTarifler().contains(tarif)) {
            kullanici.getFavoriTarifler().remove(tarif);
            kullaniciRepository.save(kullanici);
        }
    }
}