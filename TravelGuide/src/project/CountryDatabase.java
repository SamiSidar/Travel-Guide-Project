package project;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CountryDatabase {

    private static final String DB_URL = "jdbc:sqlite:travelguide.db";

   
    public static void addCountry(Country country) {
        String sql = "INSERT INTO countries(name) VALUES(?)";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, country.getName());
            pstmt.executeUpdate();

            System.out.println("Country has been added: " + country.getName());

        } catch (SQLException e) {
            System.out.println("Error with the adding. " + e.getMessage());
        }
    }

    public static void deleteCountryByName(String name) {
        String sql = "DELETE FROM countries WHERE name = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.executeUpdate();
            System.out.println(name + " country deleted.");

        } catch (SQLException e) {
            System.out.println("Error deleting country: " + e.getMessage());
        }
    }

    public static List<Country> getAllCountries() {
        List<Country> countries = new ArrayList<>();
        String sql = "SELECT * FROM countries";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Country country = new Country(
                    rs.getInt("id"),
                    rs.getString("name")
                );
                countries.add(country);
            }

        } catch (SQLException e) {
            System.out.println("Error with the listing. " + e.getMessage());
        }

        return countries;
    }

    // 3. Get a country by ID
    public static Country getCountryById(int id) {
        String sql = "SELECT * FROM countries WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Country(
                    rs.getInt("id"),
                    rs.getString("name")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error with the getting country by ID. " + e.getMessage());
        }

        return null;
    }
}



