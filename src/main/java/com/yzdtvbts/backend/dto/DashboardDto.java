package com.yzdtvbts.backend.dto;

import com.yzdtvbts.backend.entity.Ingredient;
import java.util.List;
import java.util.Map;

public class DashboardDto {
    private String userName;
    private int totalFavorites;
    private int activeIngredients;
    private int averageCalories;
    private int healthScore; // Son 7 gündeki takip düzenliliği (%)
    
    // Day Name -> (Protein, Carbs)
    private List<DailyMacroDto> weeklyMacros;
    
    // Ingredients that are running low
    private List<Ingredient> criticalStock;
    
    // Today's goals progress
    private DailyNutritionSummaryDto dailyProgress;

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public int getTotalFavorites() { return totalFavorites; }
    public void setTotalFavorites(int totalFavorites) { this.totalFavorites = totalFavorites; }

    public int getActiveIngredients() { return activeIngredients; }
    public void setActiveIngredients(int activeIngredients) { this.activeIngredients = activeIngredients; }

    public int getAverageCalories() { return averageCalories; }
    public void setAverageCalories(int averageCalories) { this.averageCalories = averageCalories; }

    public int getHealthScore() { return healthScore; }
    public void setHealthScore(int healthScore) { this.healthScore = healthScore; }

    public List<DailyMacroDto> getWeeklyMacros() { return weeklyMacros; }
    public void setWeeklyMacros(List<DailyMacroDto> weeklyMacros) { this.weeklyMacros = weeklyMacros; }

    public List<Ingredient> getCriticalStock() { return criticalStock; }
    public void setCriticalStock(List<Ingredient> criticalStock) { this.criticalStock = criticalStock; }

    public DailyNutritionSummaryDto getDailyProgress() { return dailyProgress; }
    public void setDailyProgress(DailyNutritionSummaryDto dailyProgress) { this.dailyProgress = dailyProgress; }

    public static class DailyMacroDto {
        private String dayName;
        private double protein;
        private double carbs;

        public DailyMacroDto(String dayName, double protein, double carbs) {
            this.dayName = dayName;
            this.protein = protein;
            this.carbs = carbs;
        }

        public String getDayName() { return dayName; }
        public double getProtein() { return protein; }
        public double getCarbs() { return carbs; }
    }
}
