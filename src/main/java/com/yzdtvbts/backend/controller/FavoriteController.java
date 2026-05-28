package com.yzdtvbts.backend.controller;

import com.yzdtvbts.backend.dto.AiRecipeResponseDto;
import com.yzdtvbts.backend.entity.Recipe;
import com.yzdtvbts.backend.service.FavoriteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favorites")
@CrossOrigin(origins = "*") // Geliştirme ortamı için
public class FavoriteController {

    private final FavoriteService favoriteService;

    public FavoriteController(FavoriteService favoriteService) {
        this.favoriteService = favoriteService;
    }

    @GetMapping
    public List<Recipe> getFavorites(@RequestParam Long userId) {
        return favoriteService.getUserFavorites(userId);
    }

    @PostMapping
    public ResponseEntity<?> addFavorite(@RequestParam Long userId, @RequestBody AiRecipeResponseDto recipeDto) {
        favoriteService.addFavorite(userId, recipeDto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{recipeId}")
    public ResponseEntity<?> removeFavorite(@RequestParam Long userId, @PathVariable Long recipeId) {
        favoriteService.removeFavorite(userId, recipeId);
        return ResponseEntity.ok().build();
    }
}
