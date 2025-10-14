package project;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        DatabaseField.initializeDatabase();

        // 1. Add Countries
        List<Country> countries = Arrays.asList(
            new Country(0, "Turkey"),
            new Country(0, "Italy"),
            new Country(0, "France"),
            new Country(0, "Spain"),
            new Country(0, "Japan"),
            new Country(0, "Mexico"),
            new Country(0, "Greece"),
            new Country(0, "India")
        );
        for (Country country : countries) {
            CountryDatabase.addCountry(country);
        }

        // 2. Add Cities
        String[] cityNames = {
            "Hatay", "Gaziantep", "Izmir",
            "Rome", "Milan", "Venice",
            "Paris", "Nice", "Lyon",
            "Barcelona", "Madrid", "Seville",
            "Tokyo", "Osaka", "Kyoto",
            "Mexico City", "Cancun", "Guadalajara",
            "Athens", "Thessaloniki", "Rhodes",
            "Delhi", "Mumbai", "Jaipur"
        };

        String[] cityDescriptions = {
        	    "A historic city in southern Turkey known for its rich culinary heritage.",
        	    "A southeastern Turkish city famous for baklava and pistachios.",
        	    "A coastal city on the Aegean Sea known for its vibrant atmosphere.",
        	    "The capital of Italy with ancient Roman architecture and landmarks.",
        	    "A fashion and financial hub in northern Italy.",
        	    "A romantic city built on canals in northeastern Italy.",
        	    "The capital of France, known for art, fashion, and the Eiffel Tower.",
        	    "A Mediterranean resort town known for its beaches and luxury.",
        	    "A city in France with a blend of Renaissance and modern culture.",
        	    "A Spanish city famous for Gaudí’s architecture and creativity.",
        	    "The capital of Spain with royal palaces and cultural landmarks.",
        	    "A historic Andalusian city known for flamenco and old palaces.",
        	    "Japan’s capital with a mix of tradition and futuristic innovation.",
        	    "A major Japanese city known for street food and lively districts.",
        	    "A city rich in culture and temples, once the capital of Japan.",
        	    "The capital of Mexico with ancient ruins and colonial buildings.",
        	    "A popular Mexican beach city known for its nightlife.",
        	    "A Mexican city famous for tequila and mariachi music.",
        	    "The capital of Greece, home to ancient ruins and myths.",
        	    "A coastal Greek city known for its Byzantine history.",
        	    "An island city with medieval walls and turquoise beaches.",
        	    "India’s capital, known for its monuments and street food.",
        	    "A bustling Indian metropolis and Bollywood’s heart.",
        	    "A historic city in India with palaces and pink buildings."
        	};

        
        int countryId = 1;
        for (int i = 0; i < cityNames.length; i++) {
        	CityDatabase.addCity(new City(0, cityNames[i],cityDescriptions[i], countryId, 0));;
            if ((i + 1) % 3 == 0) countryId++;
        }

        // 3. Add Foods
        String[] foodNames = {
            "Kebab", "Baklava", "Boyoz",
            "Pizza", "Risotto", "Lasagna",
            "Croissant", "Ratatouille", "Crepe",
            "Tapas", "Paella", "Tortilla",
            "Sushi", "Ramen", "Tempura",
            "Taco", "Enchilada", "Quesadilla",
            "Gyro", "Moussaka", "Dolma",
            "Biryani", "Butter Chicken", "Samosa"
        };

        String[] foodDescriptions = {
            "Spiced grilled meat served with bread.",
            "Sweet layered pastry with nuts and syrup.",
            "Savory pastry unique to Izmir.",
            "Classic flatbread with tomato, mozzarella, basil.",
            "Creamy rice with broth and Parmesan cheese.",
            "Layered pasta with meat and béchamel sauce.",
            "Flaky French pastry with butter layers.",
            "Baked vegetable stew with herbs.",
            "Thin French pancakes, sweet or savory.",
            "Small Spanish appetizers served cold or hot.",
            "Rice with seafood and saffron.",
            "Thick omelette with potatoes and eggs.",
            "Vinegared rice with raw fish or seafood.",
            "Noodle soup with meat and soy-based broth.",
            "Lightly battered and deep-fried seafood or veggies.",
            "Spiced meat wrapped in corn tortillas.",
            "Stuffed tortillas with meat and sauce.",
            "Grilled tortillas with cheese and vegetables.",
            "Pita wrap filled with meat and tzatziki.",
            "Baked eggplant with béchamel sauce.",
            "Grape leaves stuffed with rice and herbs.",
            "Spiced rice with meat and saffron.",
            "Creamy tomato-based chicken curry.",
            "Crispy fried pastry filled with potatoes and peas."
        };
     if(FoodDatabase.getAllFoods().isEmpty()) {
    	 for (int i = 0; i < foodNames.length; i++) {
             FoodDatabase.addFood(new Food(0, foodNames[i], foodDescriptions[i], i + 1));
         }
     }else {
    	 System.out.println("Foods already exist, skipping re-insertion.");
     }
        

        // 4. Add Places to Visit
        String[] placeNames = {
            "Titus Tunnel", "Zeugma Mosaic Museum", "Ephesus Ruins",
            "Colosseum", "Milan Cathedral", "St. Mark's Square",
            "Eiffel Tower", "Nice Beach", "Lyon Cathedral",
            "Sagrada Familia", "Royal Palace", "Alcazar Palace",
            "Tokyo Tower", "Osaka Castle", "Fushimi Shrine",
            "Chichen Itza", "Playa Delfines", "Tequila Town",
            "Acropolis", "White Tower", "Rhodes Old Town",
            "Taj Mahal", "Gateway of India", "Amber Fort"
        };

        String[] placeDescriptions = {
            "An ancient Roman tunnel carved into the rocks.",
            "An impressive collection of Roman mosaics.",
            "Ancient city ruins near Izmir.",
            "Famous Roman amphitheater in Rome.",
            "Gothic cathedral in Milan.",
            "Historical plaza in Venice.",
            "Global symbol of France in Paris.",
            "Pebble beach with turquoise water.",
            "Roman Catholic church in Lyon.",
            "Iconic basilica in Barcelona.",
            "Royal residence in Madrid.",
            "Medieval palace in Seville.",
            "Communications & observation tower.",
            "Famous Japanese castle with gardens.",
            "Shinto shrine with red torii gates.",
            "Mayan ruins in Yucatán.",
            "Beautiful beach in Cancun.",
            "Town known for tequila production.",
            "Ancient citadel in Athens.",
            "Landmark tower in Thessaloniki.",
            "Walled medieval city in Rhodes.",
            "Marble mausoleum in Agra.",
            "Arch monument in Mumbai.",
            "Historical fort in Jaipur."
        };

        if(PlaceToVisitDatabase.getAllPlaces().isEmpty()) {
        	for (int i = 0; i < placeNames.length; i++) {
                PlaceToVisitDatabase.addPlace(new PlaceToVisit(0, placeNames[i], placeDescriptions[i], i + 1));
            }
        }else {
        	System.out.println("Places already exist, skipping re-insertion.");
        }

        // 5. Add Comments (City, Food, Place) with Ratings
        String[] cityComments = {
            "A cultural center with rich history.",
            "Modern and organized city.",
            "Aegean breeze and lively streets.",
            "Ancient ruins and Renaissance vibes.",
            "Fashion capital full of energy.",
            "Romantic canals and architecture.",
            "Full of lights and elegance.",
            "Relaxing and beautiful coastal town.",
            "Historic yet modern blend.",
            "Art, football, and beaches.",
            "Busy city with a royal flair.",
            "Warm climate and architecture.",
            "Ultra-modern yet traditional.",
            "Food heaven and polite people.",
            "Temple culture and calmness.",
            "Lively, colorful, and spicy.",
            "Beach vibes and nightlife.",
            "Traditional with modern twist.",
            "Rich in mythology and stones.",
            "Sea breeze and calm atmosphere.",
            "Ancient fortress and sunset.",
            "Busy, colorful, and spiritual.",
            "Fast-paced and economic center.",
            "Pink city with royal heritage."
        };

        String[] foodComments = {
            "Juicy and well-seasoned meat dish.",
            "Very sweet but delicious pastry, cannot be eaten more than third pieces.",
            "Light and flavorful local bite.",
            "Authentic taste, simple and fresh.",
            "Rich and creamy dish, very filling.",
            "Perfect comfort food with layers. It's like a food that has been made by your grandmother.",
            "Crispy and buttery, great with coffee.",
            "Healthy and rustic vegetable mix.",
            "Fun to try with sweet fillings.",
            "Bold and salty snacks, tasty variety.",
            "Delightful seafood and fluffy rice.",
            "Heavy, but great for lunch.But I would not eat it again nor I miss it.",
            "Clean taste, very fresh ingredients.",
            "Perfect broth and noodle balance.",
            "Crispy, light, and flavorful.",
            "Spicy and tangy, really exciting.",
            "Soft and cheesy with a kick.",
            "Melty, cheesy and satisfying. Such a midnight snack.",
            "Savory, tender, and rich.",
            "Creamy layers, perfect portion.",
            "Sour and juicy in olive oil.",
            "Aromatic, spiced, very filling.",
            "Savory and creamy, excellent combo. ",
            "Crispy and warm with spicy dip."
        };

        String[] placeComments = {
            "Majestic and full of history.",
            "Very emotional and powerful visit.",
            "Great ruins to walk through.",
            "Amazing architecture and history.",
            "A must-see if you're in Milan.",
            "Classic tourist spot, very open.",
            "Tall, elegant, and iconic.",
            "Peaceful with great views.",
            "Beautiful gothic structure.",
            "Mind-blowing detail and size.",
            "Royal and luxurious inside.",
            "Very scenic and historic.",
            "Great view of Tokyo skyline.",
            "Beautiful castle and park.",
            "Peaceful and spiritual.",
            "Mind-blowing ancient pyramid.",
            "Relaxing beach atmosphere.",
            "Very fun small town.",
            "Incredible view of the city.",
            "Simple but elegant.",
            "Feels like a time machine.",
            "Spectacular monument of love.",
            "Lively and crowded.",
            "Huge and fun to explore."
        };

        int[] cityRatings = {5,4,4,5,4,5,5,4,4,5,5,4,5,4,5,5,4,4,2,4,5,5,4,5};
        int[] foodRatings = {5,5,4,4,5,5,4,4,5,4,5,3,5,4,3,5,5,4,5,4,4,5,5,5};
        int[] placeRatings = {5,5,4,5,3,4,5,4,5,5,4,5,4,5,5,5,4,4,5,4,5,1,5,5};

        for (int i = 0; i < 24; i++) {
            CommentDatabase.addComment(new Comment(0, cityComments[i],  "City", i + 1,0));
            CommentDatabase.addComment(new Comment(0, foodComments[i],  "Food", i + 1,0));
            CommentDatabase.addComment(new Comment(0, placeComments[i],  "PlaceToVisit", i + 1,0));
        }

        System.out.println("All countries, cities, foods, places, and comments added successfully.");
    }
}
