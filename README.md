# 🍳 Recipe Web Services: A Tale of Two APIs

> *Because one way to cook up an API is never enough!*

## 🎭 The Plot

Once upon a time, in a land where developers couldn't decide between REST and SOAP, a hero emerged (that's you!) and said: **"Why not both?"** 

And thus, this beautiful chaos was born. A recipe management system that's so indecisive about protocols, it implements BOTH REST and SOAP services. It's like having a fancy electric stove AND a vintage wood-fired oven in your kitchen. Overkill? Maybe. Awesome? Absolutely.

## 🎪 What's in the Box?

### 🌟 REST Service (The Cool Kid)
- **Tech Stack**: Spring Boot 3.5.6 + Java 17 (Because we're fancy like that)
- **Location**: `REST recipe service using SpringBoot/`
- **Personality**: Modern, sleek, JSON-loving, stateless party animal
- **Special Powers**:
  - Search recipes faster than you can say "ratatouille"
  - Calculate missing ingredients (because you ALWAYS forget something at the grocery store)
  - CRUD operations smoother than butter

### 🧙 SOAP Service (The Wise Elder)
- **Tech Stack**: Python + Spyne + MySQL (Old school but gold school)
- **Location**: `SOAP recipe service using python/`
- **Personality**: Traditional, verbose, XML-enthusiast, enterprise-ready wizard
- **Special Powers**:
  - WSDL definitions that make your DevOps team cry tears of joy
  - XML responses so structured, they could organize your sock drawer
  - Ingredients searching with the wisdom of a thousand chefs

## 🚀 Quick Start (or "How to Not Burn the Kitchen")

### For the REST-ful Chef:

```bash
cd "REST recipe service using SpringBoot"
mvn spring-boot:run
```

Visit `http://localhost:8080/api/recipes` and watch the magic happen! ✨

### For the SOAP Sorcerer:

```bash
cd "SOAP recipe service using python"
python -m venv .venv
.venv\Scripts\activate  # Windows gang
pip install -r requirements.txt
python app.py
```

WSDL available at `http://localhost:8000/?wsdl` (Yes, with a question mark. It's not questioning your life choices, we promise.)

## 🎯 Features That'll Make You Hungry

- 🔍 **Search Recipes**: By name, by ingredients, by the mood of your refrigerator
- 📝 **Full CRUD**: Create, Read, Update, Delete... and cry when you accidentally delete grandma's secret recipe
- 🥗 **Smart Ingredient Matching**: Tell it what you have, it tells you what you can cook (spoiler: probably just ramen)
- 🌍 **Recipe Origins**: Because every dish has a story, and every story needs a database table

## 🛠️ Tech Stack (AKA "The Kitchen Equipment")

| REST API | SOAP API |
|----------|----------|
| ☕ Java 17 | 🐍 Python 3.x |
| 🍃 Spring Boot | 🧪 Spyne |
| 🗄️ H2 Database | 🐬 MySQL |
| 📦 Maven | 📋 pip |
| 😎 JSON | 📜 XML |

## 📚 API Endpoints (Choose Your Adventure)

### REST Endpoints
```
GET    /api/recipes                          # List all recipes
GET    /api/recipes/{id}                     # Get one recipe
GET    /api/recipes/search/name?name=pasta   # Search by name
POST   /api/recipes                          # Create new recipe
PUT    /api/recipes/{id}                     # Update recipe
DELETE /api/recipes/{id}                     # Delete recipe (careful!)
POST   /api/recipes/{id}/missing-ingredients # What am I missing?
```

### SOAP Operations
- `search_recipes_by_ingredients` - Find recipes by what's in your fridge
- `get_recipe_by_id` - Retrieve that one perfect dish
- `list_all_recipes` - Overwhelm yourself with options
- ...and more XML goodness!

## 🎓 What You'll Learn

1. REST vs SOAP (The eternal debate, now in one repo!)
2. How to make the same feature work in two completely different ways
3. That Java and Python can coexist peacefully
4. Database design for culinary chaos
5. How to confuse your teammates during code reviews

## 🐛 Known Issues

- May cause intense cravings while coding
- Side effects include: desire to start a food blog, sudden urge to become a chef, inexplicable need to organize your spice rack
- Not responsible for weight gain from stress-eating while debugging

## 🤝 Contributing

Found a bug? Want to add more services? Maybe GraphQL? gRPC? Morse code? 

Just remember: If you break it, you buy the pizza. 🍕

## 📄 License

This project is licensed under the "Do Whatever You Want But Don't Blame Me If Your Kitchen Catches Fire" License.

## 🙏 Acknowledgments

- Coffee ☕ - The real MVP
- Stack Overflow - For existing
- That one YouTube tutorial that actually worked
- Your patience for reading this entire README

---

**Pro Tip**: If you're still reading this, you should probably be cooking instead of coding. But hey, we don't judge. 🎉

**Made with ❤️, caffeine, and questionable life choices**
