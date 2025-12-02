package com.taher.recipeapi;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecipeOrigineRepository extends JpaRepository<RecipeOrigine, Long> {
    
    // Find origine by recipe ID
    Optional<RecipeOrigine> findByRecipeId(Long recipeId);
    
    // Find all recipes with a specific origine
    List<RecipeOrigine> findByOrigineIgnoreCase(String origine);
    
    // Get all distinct origines
    @Query("SELECT DISTINCT ro.origine FROM RecipeOrigine ro WHERE ro.origine IS NOT NULL ORDER BY ro.origine")
    List<String> findAllDistinctOrigines();
    
    // Check if a recipe already has an origine
    boolean existsByRecipeId(Long recipeId);
}
