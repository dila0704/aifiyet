package com.yzdtvbts.backend.controller;

import com.yzdtvbts.backend.config.SessionConstants;
import com.yzdtvbts.backend.dto.IngredientDto;
import com.yzdtvbts.backend.entity.Ingredient;
import com.yzdtvbts.backend.service.IngredientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingredients")
@CrossOrigin(origins = "*")
public class IngredientController {

    private final IngredientService ingredientService;

    public IngredientController(IngredientService ingredientService) {
        this.ingredientService = ingredientService;
    }

    @PostMapping
    public ResponseEntity<Ingredient> addIngredient(
            @RequestBody IngredientDto ingredientDto,
            @SessionAttribute(SessionConstants.USER_ID) Long userId) {
        Ingredient savedIngredient = ingredientService.createIngredient(ingredientDto, userId);
        return new ResponseEntity<>(savedIngredient, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Ingredient>> getAllIngredients(
            @SessionAttribute(SessionConstants.USER_ID) Long userId) {
        return ResponseEntity.ok(ingredientService.getIngredients(userId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIngredient(
            @PathVariable Long id,
            @SessionAttribute(SessionConstants.USER_ID) Long userId) {
        ingredientService.deleteIngredient(id, userId);
        return ResponseEntity.noContent().build();
    }
}
