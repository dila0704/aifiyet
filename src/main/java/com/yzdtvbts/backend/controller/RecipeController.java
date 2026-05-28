package com.yzdtvbts.backend.controller;

import com.yzdtvbts.backend.dto.AiRecipeResponseDto;
import com.yzdtvbts.backend.service.TarifUreticiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tarifler")
@CrossOrigin(origins = "*")
public class RecipeController {

    private final TarifUreticiService tarifUreticiService;

    public RecipeController(TarifUreticiService tarifUreticiService) {
        this.tarifUreticiService = tarifUreticiService;
    }

    @PostMapping("/uret")
    public ResponseEntity<AiRecipeResponseDto> tarifUret(@RequestBody List<String> kullaniciMalzemeleri) {
        AiRecipeResponseDto aiRecipe = tarifUreticiService.malzemelerdenTarifUret(kullaniciMalzemeleri);
        
        if (aiRecipe.getHata() != null) {
            return ResponseEntity.badRequest().body(aiRecipe);
        }
        
        return ResponseEntity.ok(aiRecipe);
    }
}