package com.yzdtvbts.backend.repository;

import com.yzdtvbts.backend.entity.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IngredientRepository extends JpaRepository<Ingredient, Long> {

    // Yalnızca ilgili kullanıcıya ait malzemeleri getir
    List<Ingredient> findByKullaniciIdOrderByIdDesc(Long kullaniciId);

    @Query(value = "SELECT i.* FROM ingredients i " +
            "JOIN recipe_ingredients ri ON i.id = ri.ingredient_id " +
            "GROUP BY i.id, i.name " +
            "ORDER BY COUNT(ri.recipe_id) DESC LIMIT 1",
            nativeQuery = true)
    Ingredient findEnCokKullanilanMalzeme();
}
