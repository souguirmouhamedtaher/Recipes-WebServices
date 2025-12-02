package com.taher.recipeapi;

import jakarta.persistence.*;

@Entity
@Table(name = "recipe_origines")
public class RecipeOrigine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "recipe_id", unique = true)
    private Recipe recipe;
    
    @Column(nullable = false)
    private String origine;
    
    private String description;
    
    public RecipeOrigine() {}
    
    public RecipeOrigine(Recipe recipe, String origine) {
        this.recipe = recipe;
        this.origine = origine;
    }
    
    public RecipeOrigine(Recipe recipe, String origine, String description) {
        this.recipe = recipe;
        this.origine = origine;
        this.description = description;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Recipe getRecipe() { return recipe; }
    public void setRecipe(Recipe recipe) { this.recipe = recipe; }
    
    public String getOrigine() { return origine; }
    public void setOrigine(String origine) { this.origine = origine; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
