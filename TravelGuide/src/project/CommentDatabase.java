
package project;

import java.sql.*;
import java.util.*;

public class CommentDatabase {

    private static final String DB_URL = "jdbc:sqlite:travelguide.db";

    public static List<Comment> getCommentsForCity(int cityId) {
        Set<String> uniqueContents = new HashSet<>();
        List<Comment> comments = new ArrayList<>();
        String query = "SELECT * FROM comments WHERE target_type = 'City' AND target_id = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, cityId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                String content = rs.getString("content");
                if (uniqueContents.add(content)) {
                    comments.add(new Comment(
                            rs.getInt("id"),
                            content,
                            rs.getString("target_type"),
                            rs.getInt("target_id"),
                            rs.getInt("rating")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("City yorumları alınırken hata: " + e.getMessage());
        }

        return comments;
    }

    public static List<Comment> getCommentsForFoodsByCity(int cityId) {
        Set<String> uniqueContents = new HashSet<>();
        List<Comment> comments = new ArrayList<>();
        String query = "SELECT cm.* FROM comments cm " +
                       "JOIN foods f ON cm.target_id = f.id " +
                       "WHERE cm.target_type = 'Food' AND f.city_id = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, cityId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                String content = rs.getString("content");
                if (uniqueContents.add(content)) {
                    comments.add(new Comment(
                    		 rs.getInt("id"),
                             content,
                             rs.getString("target_type"),
                             rs.getInt("target_id"),
                             rs.getInt("rating")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Food yorumları alınırken hata: " + e.getMessage());
        }

        return comments;
    }

    public static List<Comment> getCommentsForPlacesByCity(int cityId) {
        Set<String> uniqueContents = new HashSet<>();
        List<Comment> comments = new ArrayList<>();
        String query = "SELECT cm.* FROM comments cm " +
                       "JOIN placestovisit p ON cm.target_id = p.id " +
                       "WHERE cm.target_type = 'PlaceToVisit' AND p.city_id = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, cityId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                String content = rs.getString("content");
                if (uniqueContents.add(content)) {
                    comments.add(new Comment(
                    		 rs.getInt("id"),
                             content,
                             rs.getString("target_type"),
                             rs.getInt("target_id"),
                             rs.getInt("rating")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Place yorumları alınırken hata: " + e.getMessage());
        }

        return comments;
    }

    public static void addComment(Comment comment) {
        String sql = "INSERT INTO comments(content, rating, target_type, target_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

        	pstmt.setString(1, comment.getContent());
        	pstmt.setInt(2, comment.getRating());  // <== Burası ÖNEMLİ
        	pstmt.setString(3, comment.getTargetType());
        	pstmt.setInt(4, comment.getTargetId());


            pstmt.executeUpdate();
            System.out.println("✅ Yorum başarıyla eklendi: " + comment.getContent());

        } catch (SQLException e) {
            System.out.println("❌ Yorum eklenirken hata oluştu: " + e.getMessage());
        }
    }
    public static double getAverageRatingForCity(int cityId) {
        String sql = "SELECT AVG(rating) as avg_rating FROM comments WHERE target_type = 'City' AND target_id = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, cityId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getDouble("avg_rating");
            }

        } catch (SQLException e) {
            System.out.println("Ortalama puan alınırken hata: " + e.getMessage());
        }
        return 0.0;
    }


}
