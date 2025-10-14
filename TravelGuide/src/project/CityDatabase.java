package project;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CityDatabase {

    private static final String DB_URL = "jdbc:sqlite:travelguide.db";

    // 1. Add city
    public static void addCity(City city) {
        String sql = "INSERT INTO cities(name, description, country_id) VALUES(?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, city.getName());
            pstmt.setString(2, city.getDescription() != null ? city.getDescription() : "");
            pstmt.setInt(3, city.getCountryId());
            pstmt.executeUpdate();

            System.out.println("City has been added. " + city.getName());

        } catch (SQLException e) {
            System.out.println("Error with the adding. " + e.getMessage());
        }
    }
    public static void deleteCityByName(String name) {
        String sql = "DELETE FROM cities WHERE name = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.executeUpdate();
            System.out.println(name + " city deleted.");

        } catch (SQLException e) {
            System.out.println("Error deleting city: " + e.getMessage());
        }
    }

    // 2. Get all cities
    public static List<City> getAllCities() {
        List<City> cityList = new ArrayList<>();
        String sql = "SELECT * FROM cities";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                City city = new City(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("description"),
                    rs.getInt("country_id"),
                    rs.getInt("rating")
                );
                cityList.add(city);
            }

        } catch (SQLException e) {
            System.out.println("Error with the listing. " + e.getMessage());
        }

        return cityList;
    }

    // 3. Update city
    public static void updateCity(City city) {
        String sql = "UPDATE cities SET name = ?, description = ?, country_id = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, city.getName());
            pstmt.setString(2, city.getDescription() != null ? city.getDescription() : "");
            pstmt.setInt(3, city.getCountryId());
            pstmt.setInt(4, city.getId());
            pstmt.executeUpdate();

            System.out.println("City has been updated: " + city.getName());

        } catch (SQLException e) {
            System.out.println("Error with the updating. " + e.getMessage());
        }
    }

    // 4. Delete city
    public static void deleteCity(int id) {
        String sql = "DELETE FROM cities WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();

            System.out.println("✅ City deleted. ID: " + id);

        } catch (SQLException e) {
            System.out.println("❌ Error deleting city: " + e.getMessage());
        }
    }

    // 5. Get foods by city name
    public static List<Food> getFoodsByCity(String selectedCity) {
        List<Food> foods = new ArrayList<>();
        String query = "SELECT DISTINCT f.id, f.name, f.description, f.city_id FROM foods f " +
                       "JOIN cities c ON f.city_id = c.id WHERE c.name = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, selectedCity);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
            	Food food = new Food(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("description"),
                rs.getInt("city_id")
               );

                foods.add(food);
            }

        } catch (SQLException e) {
            System.out.println("Error fetching foods: " + e.getMessage());
        }

        return foods;
    }



    // 6. Get places to visit by city name
    public static List<PlaceToVisit> getPlacesToVisitByCity(String selectedCity) {
        List<PlaceToVisit> places = new ArrayList<>();
        String query = "SELECT DISTINCT p.id, p.name, p.description, p.city_id FROM placestovisit p " +
                       "JOIN cities c ON p.city_id = c.id WHERE c.name = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, selectedCity);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String description = rs.getString("description");
                int cityId = rs.getInt("city_id");

                places.add(new PlaceToVisit(id, name, description, cityId));
            }

        } catch (SQLException e) {
            System.out.println("Error fetching places: " + e.getMessage());
        }

        return places;
    }
    public static City getCityByName(String cityName) {
        String sql = "SELECT * FROM cities WHERE name = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, cityName);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new City(
                		rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getInt("country_id"),
                        rs.getInt("rating")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error fetching city by name: " + e.getMessage());
        }

        return null;
    }

}
