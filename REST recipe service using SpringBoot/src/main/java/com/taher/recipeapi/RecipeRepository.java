package com.taher.recipeapi;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    
    // Recherche basique par nom
    List<Recipe> findByNameContainingIgnoreCase(String name);
    
    // Recherche par ingrédients (requête custom)
    @Query("SELECT DISTINCT r FROM Recipe r JOIN r.ingredients i WHERE i.name IN :ingredients")
    List<Recipe> findByIngredientNames(@Param("ingredients") List<String> ingredients);
}