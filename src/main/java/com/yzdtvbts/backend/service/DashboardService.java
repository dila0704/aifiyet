package com.yzdtvbts.backend.service;

import com.yzdtvbts.backend.dto.DashboardDto;
import com.yzdtvbts.backend.dto.DailyNutritionSummaryDto;
import com.yzdtvbts.backend.entity.DailyNutritionLog;
import com.yzdtvbts.backend.entity.Ingredient;
import com.yzdtvbts.backend.entity.Kullanici;
import com.yzdtvbts.backend.repository.DailyNutritionLogRepository;
import com.yzdtvbts.backend.repository.IngredientRepository;
import com.yzdtvbts.backend.repository.KullaniciRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final KullaniciRepository kullaniciRepository;
    private final IngredientRepository ingredientRepository;
    private final DailyNutritionLogRepository logRepository;
    private final NutritionService nutritionService;

    public DashboardService(KullaniciRepository kullaniciRepository, IngredientRepository ingredientRepository, DailyNutritionLogRepository logRepository, NutritionService nutritionService) {
        this.kullaniciRepository = kullaniciRepository;
        this.ingredientRepository = ingredientRepository;
        this.logRepository = logRepository;
        this.nutritionService = nutritionService;
    }

    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public DashboardDto getDashboardSummary(Long userId) {
        DashboardDto dto = new DashboardDto();

        // 1. Total Favorites & User Info
        Kullanici kullanici = getUser(userId);
        dto.setUserName(kullanici.getAd());
        dto.setTotalFavorites(kullanici.getFavoriTarifler() != null ? kullanici.getFavoriTarifler().size() : 0);

        // 2. Active Ingredients & Critical Stock (yalnızca bu kullanıcının malzemeleri)
        List<Ingredient> allIngredients = ingredientRepository.findByKullaniciIdOrderByIdDesc(userId);
        dto.setActiveIngredients(allIngredients.size());
        
        List<Ingredient> critical = allIngredients.stream()
            .filter(i -> (i.getAmount() != null && i.getAmount() <= 2)) // Example condition
            .limit(5)
            .collect(Collectors.toList());
        dto.setCriticalStock(critical);

        // 3. Weekly Macros & Average Calories
        LocalDate today = LocalDate.now();
        LocalDate weekAgo = today.minusDays(6);
        List<DailyNutritionLog> weeklyLogs = logRepository.findByKullaniciIdAndTarihBetween(userId, weekAgo, today);
        
        int totalCals = 0;
        Map<LocalDate, List<DailyNutritionLog>> logsByDate = weeklyLogs.stream().collect(Collectors.groupingBy(DailyNutritionLog::getTarih));
        
        List<DashboardDto.DailyMacroDto> weeklyMacros = new ArrayList<>();
        
        for (int i = 0; i < 7; i++) {
            LocalDate d = weekAgo.plusDays(i);
            List<DailyNutritionLog> dayLogs = logsByDate.getOrDefault(d, Collections.emptyList());
            
            double protein = dayLogs.stream().mapToDouble(DailyNutritionLog::getAlinanProtein).sum();
            double carbs = dayLogs.stream().mapToDouble(DailyNutritionLog::getAlinanKarbonhidrat).sum();
            totalCals += dayLogs.stream().mapToInt(DailyNutritionLog::getAlinanKalori).sum();
            
            String dayName = d.getDayOfWeek().getDisplayName(TextStyle.SHORT, new Locale("tr"));
            weeklyMacros.add(new DashboardDto.DailyMacroDto(dayName, protein, carbs));
        }
        
        dto.setWeeklyMacros(weeklyMacros);
        dto.setAverageCalories(weeklyLogs.isEmpty() ? 0 : totalCals / 7);

        // Sağlık skoru: son 7 günde öğün kaydı yapılan gün sayısına göre takip düzenliliği
        int trackedDays = logsByDate.size();
        dto.setHealthScore((int) Math.round((trackedDays / 7.0) * 100));

        // 4. Daily Progress
        DailyNutritionSummaryDto todaySummary = nutritionService.getDailySummary(userId, today);
        dto.setDailyProgress(todaySummary);

        return dto;
    }

    private Kullanici getUser(Long userId) {
        if (userId == null) {
            throw com.yzdtvbts.backend.exception.ApiException.badRequest("Kullanıcı kimliği belirtilmedi.");
        }
        return kullaniciRepository.findById(userId)
                .orElseThrow(() -> com.yzdtvbts.backend.exception.ApiException.notFound("Kullanıcı bulunamadı."));
    }
}
