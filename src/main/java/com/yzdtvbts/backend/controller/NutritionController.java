package com.yzdtvbts.backend.controller;

import com.yzdtvbts.backend.dto.DailyNutritionSummaryDto;
import com.yzdtvbts.backend.entity.DailyNutritionLog;
import com.yzdtvbts.backend.service.NutritionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/nutrition")
@CrossOrigin(origins = "*")
public class NutritionController {

    private final NutritionService nutritionService;

    public NutritionController(NutritionService nutritionService) {
        this.nutritionService = nutritionService;
    }

    @PostMapping("/log")
    public ResponseEntity<DailyNutritionLog> logMeal(@RequestParam Long userId, @RequestParam Long recipeId, @RequestParam String ogunTipi) {
        DailyNutritionLog log = nutritionService.logMeal(userId, recipeId, ogunTipi);
        return ResponseEntity.ok(log);
    }

    @GetMapping("/summary")
    public ResponseEntity<DailyNutritionSummaryDto> getDailySummary(@RequestParam Long userId, @RequestParam(required = false) String date) {
        LocalDate localDate = date != null ? LocalDate.parse(date) : LocalDate.now();
        DailyNutritionSummaryDto summary = nutritionService.getDailySummary(userId, localDate);
        return ResponseEntity.ok(summary);
    }
}
