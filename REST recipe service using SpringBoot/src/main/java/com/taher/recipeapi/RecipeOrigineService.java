package com.taher.recipeapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeOrigineService {
    
    @Autowired
    private RecipeOrigineRepository recipeOrigineRepository;
    
    @Autowired
    private RecipeRepository recipeRepository;
    
    // Get all recipe origines
    public List<RecipeOrigine> getAllRecipeOrigines() {
        return recipeOrigineRepository.findAll();
    }
    
    // Get origine by ID
    public RecipeOrigine getOrigineById(Long id) {
        return recipeOrigineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recipe origine not found: " + id));
    }
    
    // Get origine by recipe ID
    public RecipeOrigine getOrigineByRecipeId(Long recipeId) {
        return recipeOrigineRepository.findByRecipeId(recipeId)
                .orElseThrow(() -> new RuntimeException("No origine found for recipe: " + recipeId));
    }
    
    // Get all recipes with a specific origine
    public List<RecipeOrigine> getRecipesByOrigine(String origine) {
        return recipeOrigineRepository.findByOrigineIgnoreCase(origine);
    }
    
    // Get all distinct cuisines/origines
    public List<String> getAllCuisines() {
        return recipeOrigineRepository.findAllDistinctOrigines();
    }
    
    // Create or assign origine to a recipe
    public RecipeOrigine createRecipeOrigine(Long recipeId, RecipeOrigine recipeOrigine) {
        // Check if recipe exists
        Recipe recipe = recipeRepository.findById(recipeId)
                .orElseThrow(() -> new RuntimeException("Recipe not found: " + recipeId));
        
        // Check if recipe already has an origine
        if (recipeOrigineRepository.existsByRecipeId(recipeId)) {
            throw new RuntimeException("Recipe already has an origine assigned");
        }
        
        recipeOrigine.setRecipe(recipe);
        return recipeOrigineRepository.save(recipeOrigine);
    }
    
    // Update recipe origine
    public RecipeOrigine updateRecipeOrigine(Long id, RecipeOrigine origineDetails) {
        RecipeOrigine origine = getOrigineById(id);
        
        origine.setOrigine(origineDetails.getOrigine());
        origine.setDescription(origineDetails.getDescription());
        
        return recipeOrigineRepository.save(origine);
    }
    
    // Delete recipe origine
    public void deleteRecipeOrigine(Long id) {
        RecipeOrigine origine = getOrigineById(id);
        recipeOrigineRepository.delete(origine);
    }
}
