package project;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FoodDatabase {
	
	 private static final String DB_URL = "jdbc:sqlite:travelguide.db";

	 
	    public static void addFood(Food food) {
	        String sql = "INSERT INTO foods(name, description, city_id) VALUES(?, ?, ?)";

	        try (Connection conn = DriverManager.getConnection(DB_URL);
	             PreparedStatement pstmt = conn.prepareStatement(sql)) {

	            pstmt.setString(1, food.getName());
	            pstmt.setString(2, food.getDescription());
	            pstmt.setInt(3, food.getCityId());
	            pstmt.executeUpdate();

	            System.out.println("Food has been added. " + food.getName());

	        } catch (SQLException e) {
	            System.out.println("Error with the adding." + e.getMessage());
	        }
	    }
	    public static void deleteFood(String name) {
	        String sql = "DELETE FROM foods WHERE name = ?";

	        try (Connection conn = DriverManager.getConnection(DB_URL);
	             PreparedStatement pstmt = conn.prepareStatement(sql)) {

	            pstmt.setString(1, name);
	            pstmt.executeUpdate();
	            System.out.println(name + " food deleted.");

	        } catch (SQLException e) {
	            System.out.println("Error deleting food: " + e.getMessage());
	        }
	    }


	    public static List<Food> getAllFoods(){
	    	List<Food> foodList=new ArrayList<>();
	    	String sql = "SELECT id,name,description,city_id FROM foods";
	    	
	    	try(Connection conn = DriverManager.getConnection(DB_URL);
	    			Statement stmt = conn.createStatement();
	    			ResultSet rs = stmt.executeQuery(sql)) {
	    		
	    		while (rs.next()) {
	    			int id = rs.getInt("id");
	    			String name = rs.getString("name");
	    			String description = rs.getString("description");
	    			int cityId = rs.getInt("city_id");
	    			
	    			foodList.add(new Food(id,name,description,cityId));
	    		}
	    	}catch(SQLException e) {
	    		System.out.println("Error fetching all foods: " + e.getMessage());
	    	}
	    	
	    	return foodList;
	
}


	 
	    public static void updateFood(Food food) {
	        String sql = "UPDATE foods SET name = ?, description = ?, city_id = ? WHERE id = ?";

	        try (Connection conn = DriverManager.getConnection(DB_URL);
	             PreparedStatement pstmt = conn.prepareStatement(sql)) {

	            pstmt.setString(1, food.getName());
	            pstmt.setString(2, food.getDescription());
	            pstmt.setInt(3, food.getCityId());
	            pstmt.setInt(4, food.getId());
	            pstmt.executeUpdate();

	            System.out.println("Food has been updated. " + food.getName());

	        } catch (SQLException e) {
	            System.out.println("Error with the updating. " + e.getMessage());
	        }
	    }

	    // 4. Yemek sil
	    public static void deleteFood(int id) {
	        String sql = "DELETE FROM foods WHERE id = ?";

	        try (Connection conn = DriverManager.getConnection(DB_URL);
	             PreparedStatement pstmt = conn.prepareStatement(sql)) {

	            pstmt.setInt(1, id);
	            pstmt.executeUpdate();

	            System.out.println("Food has been deleted. ID: " + id);

	        } catch (SQLException e) {
	            System.out.println("Error with the deleting. " + e.getMessage());
	        }
	    }

}
