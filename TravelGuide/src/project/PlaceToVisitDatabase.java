package project;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlaceToVisitDatabase {

    private static final String DB_URL = "jdbc:sqlite:travelguide.db";

    
    public static void addPlace(PlaceToVisit place) {
        String sql = "INSERT INTO placestovisit(name, description, city_id) VALUES(?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, place.getName());
            pstmt.setString(2, place.getDescription());
            pstmt.setInt(3, place.getCityId());
            pstmt.executeUpdate();

            System.out.println("Places has been added. " + place.getName());

        } catch (SQLException e) {
            System.out.println("Error with the adding. " + e.getMessage());
        }
    }
    public static void deletePlaceByName(String name) {
        String sql = "DELETE FROM places WHERE name = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.executeUpdate();
            System.out.println(name + " place deleted.");

        } catch (SQLException e) {
            System.out.println("Error deleting place: " + e.getMessage());
        }
    }


    public static List<PlaceToVisit> getAllPlaces() {
        List<PlaceToVisit> places = new ArrayList<>();
        String sql = "SELECT * FROM placestovisit";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
            	PlaceToVisit place = new PlaceToVisit(
            		    rs.getInt("id"),
            		    rs.getString("name"),
            		    rs.getString("description"),
            		    rs.getInt("city_id")
            		);
            	places.add(place);
            }

        } catch (SQLException e) {
            System.out.println(" Error with the listing. " + e.getMessage());
        }

        return places;
    }
}
