package com.yzdtvbts.backend.service;

import com.yzdtvbts.backend.dto.DailyNutritionSummaryDto;
import com.yzdtvbts.backend.entity.DailyNutritionLog;
import com.yzdtvbts.backend.entity.Kullanici;
import com.yzdtvbts.backend.entity.Recipe;
import com.yzdtvbts.backend.repository.DailyNutritionLogRepository;
import com.yzdtvbts.backend.repository.KullaniciRepository;
import com.yzdtvbts.backend.repository.RecipeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class NutritionService {

    private final DailyNutritionLogRepository dailyLogRepository;
    private final KullaniciRepository kullaniciRepository;
    private final RecipeRepository recipeRepository;

    public NutritionService(DailyNutritionLogRepository dailyLogRepository, KullaniciRepository kullaniciRepository, RecipeRepository recipeRepository) {
        this.dailyLogRepository = dailyLogRepository;
        this.kullaniciRepository = kullaniciRepository;
        this.recipeRepository = recipeRepository;
    }

    public DailyNutritionLog logMeal(Long userId, Long recipeId, String ogunTipi) {
        Kullanici kullanici = kullaniciRepository.findById(userId)
                .orElseThrow(() -> com.yzdtvbts.backend.exception.ApiException.notFound("Kullanıcı bulunamadı"));
        Recipe recipe = recipeRepository.findById(recipeId)
                .orElseThrow(() -> com.yzdtvbts.backend.exception.ApiException.notFound("Tarif bulunamadı. Lütfen önce favorilerinize bir tarif ekleyin."));

        DailyNutritionLog log = new DailyNutritionLog();
        log.setKullanici(kullanici);
        log.setTarih(LocalDate.now());
        log.setOgunTipi(ogunTipi);
        log.setTuketilenTarif(recipe);
        
        try { log.setAlinanKalori(recipe.getKalori() != null ? Integer.parseInt(recipe.getKalori().replaceAll("[^0-9]", "")) : 0); } catch (Exception e) { log.setAlinanKalori(0); }
        try { log.setAlinanProtein(recipe.getProtein() != null ? Double.parseDouble(recipe.getProtein().replaceAll("[^0-9.]", "")) : 0); } catch (Exception e) { log.setAlinanProtein(0); }
        try { log.setAlinanKarbonhidrat(recipe.getKarbonhidrat() != null ? Double.parseDouble(recipe.getKarbonhidrat().replaceAll("[^0-9.]", "")) : 0); } catch (Exception e) { log.setAlinanKarbonhidrat(0); }
        try { log.setAlinanYag(recipe.getYag() != null ? Double.parseDouble(recipe.getYag().replaceAll("[^0-9.]", "")) : 0); } catch (Exception e) { log.setAlinanYag(0); }

        return dailyLogRepository.save(log);
    }

    public DailyNutritionSummaryDto getDailySummary(Long userId, LocalDate date) {
        List<DailyNutritionLog> logs = dailyLogRepository.findByKullaniciIdAndTarih(userId, date);
        DailyNutritionSummaryDto summary = new DailyNutritionSummaryDto();
        
        int kalori = 0;
        double protein = 0, karb = 0, yag = 0;
        
        for (DailyNutritionLog log : logs) {
            kalori += log.getAlinanKalori();
            protein += log.getAlinanProtein();
            karb += log.getAlinanKarbonhidrat();
            yag += log.getAlinanYag();
        }
        
        summary.setToplamKalori(kalori);
        summary.setToplamProtein(protein);
        summary.setToplamKarbonhidrat(karb);
        summary.setToplamYag(yag);
        
        return summary;
    }
}
