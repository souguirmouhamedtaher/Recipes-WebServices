package com.taher.recipeapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MissingIngredientsService {
    
    @Autowired
    private RecipeService recipeService;
    
    public MissingIngredientsResponse getMissingIngredients(Long recipeId, List<String> userIngredients) {
        // 1. Récupérer la recette
        Recipe recipe = recipeService.getRecipeById(recipeId);
        
        // 2. Calculer les ingrédients manquants
        List<MissingIngredient> missingIngredients = new ArrayList<>();
        boolean canCook = true;
        
        for (RecipeIngredient recipeIngredient : recipe.getIngredients()) {
            if (!hasIngredient(recipeIngredient.getName(), userIngredients)) {
                missingIngredients.add(new MissingIngredient(
                    recipeIngredient.getName(),
                    recipeIngredient.getQuantity(),
                    recipeIngredient.getUnit(),
                    recipeIngredient.getRequired()
                ));
                
                if (recipeIngredient.getRequired()) {
                    canCook = false;
                }
            }
        }
        
        return new MissingIngredientsResponse(recipe, missingIngredients, canCook);
    }
    
    private boolean hasIngredient(String recipeIngredient, List<String> userIngredients) {
        // Logique simple de matching
        return userIngredients.stream()
                .anyMatch(userIng -> userIng.equalsIgnoreCase(recipeIngredient));
    }
    
    // CLASSES INTERNES POUR LA RÉPONSE
    public static class MissingIngredientsResponse {
        private Recipe recipe;
        private List<MissingIngredient> missingIngredients;
        private boolean canCook;
        
        public MissingIngredientsResponse(Recipe recipe, List<MissingIngredient> missingIngredients, boolean canCook) {
            this.recipe = recipe;
            this.missingIngredients = missingIngredients;
            this.canCook = canCook;
        }
        
        // Getters
        public Recipe getRecipe() { return recipe; }
        public List<MissingIngredient> getMissingIngredients() { return missingIngredients; }
        public boolean isCanCook() { return canCook; }
    }
    
    public static class MissingIngredient {
        private String name;
        private Double quantity;
        private String unit;
        private Boolean required;
        
        public MissingIngredient(String name, Double quantity, String unit, Boolean required) {
            this.name = name;
            this.quantity = quantity;
            this.unit = unit;
            this.required = required;
        }
        
        // Getters
        public String getName() { return name; }
        public Double getQuantity() { return quantity; }
        public String getUnit() { return unit; }
        public Boolean getRequired() { return required; }
    }
}