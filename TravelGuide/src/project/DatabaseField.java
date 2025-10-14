package project;

	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.SQLException;
	import java.sql.Statement;

	public class DatabaseField {

		    public static void initializeDatabase() {
		        String url = "jdbc:sqlite:travelguide.db"; 

		        try (Connection conn = DriverManager.getConnection(url);
		             Statement stmt = conn.createStatement()) {
		        	
		        	String countryTable = "CREATE TABLE IF NOT EXISTS countries (" +
		        		    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
		        		    "name TEXT NOT NULL);";

		        		String cityTable = "CREATE TABLE IF NOT EXISTS cities (" +
		        		    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
		        		    "name TEXT NOT NULL," +
		        		    "description TEXT," +
		        		    "country_id INTEGER," +
		        		    "FOREIGN KEY(country_id) REFERENCES countries(id));";

		        		String foodTable = "CREATE TABLE IF NOT EXISTS foods (" +
		        		    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
		        		    "name TEXT NOT NULL," +
		        		    "description TEXT," +
		        		    "city_id INTEGER," +
		        		    "FOREIGN KEY(city_id) REFERENCES cities(id));";

		        		String commentTable = "CREATE TABLE IF NOT EXISTS comments (" +
		        		    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
		        		    "content TEXT," +
		        		    "rating INTEGER," +
		        		    "target_type TEXT," +
		        		    "target_id INTEGER);";

		        		String placeTable = "CREATE TABLE IF NOT EXISTS placestovisit (" +
		        		    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
		        		    "name TEXT NOT NULL," +
		        		    "description TEXT," +
		        		    "city_id INTEGER," +
		        		    "FOREIGN KEY(city_id) REFERENCES cities(id));";

		        		// Execute
		        		stmt.execute(countryTable);
		        		stmt.execute(cityTable);
		        		stmt.execute(foodTable);
		        		stmt.execute(commentTable);
		        		stmt.execute(placeTable);


		            System.out.println("Database has been created succesfuly.");

		        } catch (SQLException e) {
		            System.out.println("Error: " + e.getMessage());
		        }
		    }
		}

		



