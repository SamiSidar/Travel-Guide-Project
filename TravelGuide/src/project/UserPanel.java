package project;
//UserPanel.java - GUI for viewing and commenting on city-related information
import javax.swing.*;
import java.util.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;

public class UserPanel {
	 // GUI components and data structure
    private JFrame frame;
    private JComboBox<String> countryBox;
    private JComboBox<String> cityBox;
    private Map<String, List<String>> countryCityMap = new LinkedHashMap<>();
    private JTextArea infoArea;
    private JLabel lblCityRating;
    private JTextField RatingArea;

    public UserPanel() {
    	 // --- Initialize countryCityMap from database ---
        List<City> cities = CityDatabase.getAllCities();
        for (City city : cities) {
            Country country = CountryDatabase.getCountryById(city.getCountryId());
            String countryName = country.getName();

            countryCityMap.putIfAbsent(countryName, new ArrayList<>());
            List<String> cityList = countryCityMap.get(countryName);
            if (!cityList.contains(city.getName())) {
                cityList.add(city.getName());
            }
        }
        
       

        // --- Setup frame ---

        frame = new JFrame("User Panel");
        frame.getContentPane().setBackground(new Color(255, 182, 193));
        frame.setSize(900, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);
        // --- Country label and dropdown ---
        JLabel lblCountry = new JLabel("COUNTRY:");
        lblCountry.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
        lblCountry.setBounds(32, 41, 80, 30);
        frame.getContentPane().add(lblCountry);

        countryBox = new JComboBox<>();
        countryBox.setBackground(new Color(255, 255, 255));
        
        countryBox.setBounds(122, 41, 150, 30);
        frame.getContentPane().add(countryBox);
        // --- City label and dropdown ---

        JLabel lblCity = new JLabel("CITY");
        lblCity.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
        lblCity.setBounds(32, 88, 80, 30);
        frame.getContentPane().add(lblCity);
        // --- Button to refresh countries list ---

        JButton btnRefreshCountries = new JButton("R");
        btnRefreshCountries.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 10));
        btnRefreshCountries.setBounds(282, 41, 41, 30); // Yerini dilediğin gibi ayarlayabilirsin
        btnRefreshCountries.setBackground(new Color(135, 206, 250));
        btnRefreshCountries.setForeground(Color.BLACK);

        btnRefreshCountries.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                refreshCountryList();
                JOptionPane.showMessageDialog(frame, "Country list updated.");
            }
        });

        frame.getContentPane().add(btnRefreshCountries);

        
        cityBox = new JComboBox<>();
        cityBox.setBounds(122, 88, 150, 30);
        frame.getContentPane().add(cityBox);
        // --- Label for average rating ---

        lblCityRating = new JLabel("CITY RATING: ");
        lblCityRating.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
        lblCityRating.setBounds(420, 444, 150, 25);
        frame.getContentPane().add(lblCityRating);
        // --- Info area ---

        infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(infoArea);
        scrollPane.setBounds(32, 153, 351, 360);
        frame.getContentPane().add(scrollPane);
        // --- Comment type selection ---

        JLabel lblCommentType = new JLabel("TYPE OF COMMENT");
        lblCommentType.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
        lblCommentType.setBounds(420, 41, 150, 30);
        frame.getContentPane().add(lblCommentType);

        String[] types = { "City", "Food", "PlaceToVisit" };
        JComboBox<String> commentTypeBox = new JComboBox<>(types);
        commentTypeBox.setBounds(557, 41, 150, 30);
        frame.getContentPane().add(commentTypeBox);
        // --- Comment input field ---
        JLabel lblComment = new JLabel("COMMENT");
        lblComment.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
        lblComment.setBounds(420, 88, 127, 30);
        frame.getContentPane().add(lblComment);

        JTextField commentField = new JTextField();
        commentField.setBounds(557, 89, 150, 30);
        frame.getContentPane().add(commentField);
        // --- Rating selection ---
        JLabel lblRating = new JLabel(" RATING FOR CITY");
        lblRating.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
        lblRating.setBounds(420, 130, 134, 30);
        frame.getContentPane().add(lblRating);

        JComboBox<Integer> ratingBox = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5});
        ratingBox.setBounds(557, 130, 50, 30);
        frame.getContentPane().add(ratingBox);
     // --- Submit comment button ---
        JButton submitBtn = new JButton("SEND COMMENT");
        submitBtn.setForeground(Color.BLACK);
        submitBtn.setBackground(new Color(0, 255, 255));
        submitBtn.setBackground(new Color(0, 120, 215));
       
        submitBtn.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 10));
        submitBtn.setBounds(557, 170, 164, 30);
        frame.getContentPane().add(submitBtn);
     // --- Rating display area ---
        RatingArea = new JTextField();
        RatingArea.setBounds(420, 488, 187, 25);
        RatingArea.setEditable(false);
        RatingArea.setColumns(10);
        frame.getContentPane().add(RatingArea);
     // --- Country selection changes city list ---
        countryBox.addActionListener(e -> {
            String selectedCountry = (String) countryBox.getSelectedItem();
            List<String> citiesList = countryCityMap.get(selectedCountry);
            cityBox.removeAllItems();

            if (citiesList != null) {
                for (String city : citiesList) {
                    cityBox.addItem(city);
                }
            } else {
                System.out.println("Uyarı: " + selectedCountry + " için şehir listesi bulunamadı.");
            }

        });

        //  City selection updates info 
        cityBox.addActionListener(e -> updateInfo());
        // Submit button action 
        submitBtn.addActionListener(e -> {
            String commentText = commentField.getText().trim();
            String type = (String) commentTypeBox.getSelectedItem();
            int rating = (type.equals("City")) ? (Integer) ratingBox.getSelectedItem() : 5;

            String selectedCity = (String) cityBox.getSelectedItem();
            if (selectedCity == null || commentText.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please, enter a city and comment.");
                return;
            }

            City selectedCityObj = CityDatabase.getCityByName(selectedCity);
            if (selectedCityObj == null) return;
            int cityId = selectedCityObj.getId();

            int targetId = -1;
            switch (type) {
                case "City":
                    targetId = cityId;
                    break;
                case "Food":
                    List<Food> foods = CityDatabase.getFoodsByCity(selectedCity);
                    if (!foods.isEmpty()) targetId = foods.get(0).getId();
                    break;
                case "PlaceToVisit":
                    List<PlaceToVisit> places = CityDatabase.getPlacesToVisitByCity(selectedCity);
                    if (!places.isEmpty()) targetId = places.get(0).getId();
                    break;
            }

            if (targetId != -1) {
                Comment newComment = new Comment(0, commentText, type, targetId, rating);
                CommentDatabase.addComment(newComment);
                JOptionPane.showMessageDialog(frame, "Comment Added!");
                commentField.setText("");
                updateInfo();
            } else {
                JOptionPane.showMessageDialog(frame, "Comment did not add, target couldn't find.");
            }
        });

        frame.setVisible(true);
    }
 // --- Updates displayed info when city is selected ---
    private void updateInfo() {
        String selectedCity = (String) cityBox.getSelectedItem();
        if (selectedCity != null) {
            List<Food> foods = CityDatabase.getFoodsByCity(selectedCity);
            List<PlaceToVisit> places = CityDatabase.getPlacesToVisitByCity(selectedCity);
            City selectedCityObj = CityDatabase.getCityByName(selectedCity);
            if (selectedCityObj == null) return;
            int cityId = selectedCityObj.getId();

            List<Comment> cityComments = CommentDatabase.getCommentsForCity(cityId);
            List<Comment> foodComments = CommentDatabase.getCommentsForFoodsByCity(cityId);
            List<Comment> placeComments = CommentDatabase.getCommentsForPlacesByCity(cityId);

            double avgRating = CommentDatabase.getAverageRatingForCity(cityId);
            lblCityRating.setText("CITY RATING: ⭐ " + avgRating);
            RatingArea.setText(String.format("%.2f", avgRating));

            StringBuilder sb = new StringBuilder();
            sb.append("CITY: ").append(selectedCity).append("\n\n");

            sb.append("🍽️ FOODS:\n");
            Set<String> uniqueFoodKeys = new HashSet<>();
            for (Food food : foods) {
                String key = food.getName() + "|" + food.getDescription();
                if (uniqueFoodKeys.add(key)) {
                    sb.append(" - ").append(food.getName()).append(": ").append(food.getDescription()).append("\n");
                }
            }

            sb.append("\n🗺️ PLACES TO VISIT:\n");
            Set<String> uniquePlaceKeys = new HashSet<>();
            for (PlaceToVisit place : places) {
                String key = place.getName() + "|" + place.getDescription();
                if (uniquePlaceKeys.add(key)) {
                    sb.append(" - ").append(place.getName()).append(": ").append(place.getDescription()).append("\n");
                }
            }

            sb.append("\n🏙️ CITY COMMENTS:\n");
            Set<String> uniqueCityComments = new HashSet<>();
            for (Comment c : cityComments) {
                if (uniqueCityComments.add(c.getContent())) {
                    sb.append(" - ").append(c.getContent()).append("\n");
                }
            }

            sb.append("\n🍽️ FOOD COMMENTS:\n");
            Set<String> uniqueFoodComments = new HashSet<>();
            for (Comment c : foodComments) {
                if (uniqueFoodComments.add(c.getContent())) {
                    sb.append(" - ").append(c.getContent()).append("\n");
                }
            }

            sb.append("\n🗺️ PLACE COMMENTS:\n");
            Set<String> uniquePlaceComments = new HashSet<>();
            for (Comment c : placeComments) {
                if (uniquePlaceComments.add(c.getContent())) {
                    sb.append(" - ").append(c.getContent()).append("\n");
                }
            }

            infoArea.setText(sb.toString().replace("\\n", "\n"));
        }
    }
    // --- Refreshes the country dropdown and map ---
    private void refreshCountryList() {
        countryCityMap.clear();
        countryBox.removeAllItems();

        List<Country> countries = CountryDatabase.getAllCountries(); 
        for (Country country : countries) {
            String countryName = country.getName();
            countryCityMap.putIfAbsent(countryName, new ArrayList<>()); 
        }

        List<City> cities = CityDatabase.getAllCities();
        for (City city : cities) {
            Country country = CountryDatabase.getCountryById(city.getCountryId());
            if (country != null) {
                String countryName = country.getName();
                List<String> cityList = countryCityMap.get(countryName);
                if (cityList != null && !cityList.contains(city.getName())) {
                    cityList.add(city.getName());
                }
            }
        }

        for (String country : countryCityMap.keySet()) {
            countryBox.addItem(country);
        }
    }


}   