package project;
import project.CityFileIO;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.Color;

public class AdminPanel {
	// TEXT FIELDS FOR INPUT
	private JTextField NAME;
	private JTextField ID;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JTextField textField_5;
	private JTextField textField_6;
	private JTextField textField_7;
	private JTextField textField_8;
	private JTextField textField_9;
	private JTextField textField_10;
	private JTextField textField_11;
	public AdminPanel() {
		// Create and configure the main frame:
        JFrame frame = new JFrame("Admin Panel");
        frame.getContentPane().setBackground(new Color(255, 182, 193));
        frame.setSize(650, 750);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

     // --- Export/Import buttons for cities ---
        JButton exportCityBtn = new JButton("Export cities");
        exportCityBtn.setBounds(10, 618, 150, 25);
        exportCityBtn.addActionListener(e -> CityFileIO.showExportDialog("city"));
        frame.getContentPane().add(exportCityBtn);

        JButton importCityBtn = new JButton("Import cities");
        importCityBtn.setBounds(10, 653, 150, 25);
        importCityBtn.addActionListener(e -> CityFileIO.showImportDialog("city"));
        frame.getContentPane().add(importCityBtn);
        // --- Export/Import buttons for food ---
        JButton exportFoodBtn = new JButton("Export cities");
        exportFoodBtn.setBounds(390, 250, 150, 25);
        exportFoodBtn.addActionListener(e -> CityFileIO.showExportDialog("food"));
        frame.getContentPane().add(exportFoodBtn);

        JButton importFoodBtn = new JButton("Import cities");
        importFoodBtn.setBounds(390, 281, 150, 25);
        importFoodBtn.addActionListener(e -> CityFileIO.showImportDialog("food"));
        frame.getContentPane().add(importFoodBtn);
     // --- Export/Import buttons for places ---
        JButton exportPlaceBtn = new JButton("Export cities");
        exportPlaceBtn.setBounds(390, 618, 150, 25);
        exportPlaceBtn.addActionListener(e -> CityFileIO.showExportDialog("place"));
        frame.getContentPane().add(exportPlaceBtn);

        JButton importPlaceBtn = new JButton("Import cities");
        importPlaceBtn.setBounds(390, 653, 150, 25);
        importPlaceBtn.addActionListener(e -> CityFileIO.showImportDialog("place"));
        frame.getContentPane().add(importPlaceBtn);
     // --- COUNTRY SECTION LABELS ---
        JLabel lblNewLabel = new JLabel("COUNTRY");
        lblNewLabel.setFont(new Font("Impact", Font.PLAIN, 16));
        lblNewLabel.setBounds(72, 41, 107, 29);
        frame.getContentPane().add(lblNewLabel);
        
        JLabel lblNewLabel_1 = new JLabel("NAME");
        lblNewLabel_1.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
        lblNewLabel_1.setBounds(10, 99, 81, 22);
        frame.getContentPane().add(lblNewLabel_1);
        
        JLabel lblNewLabel_1_1 = new JLabel("ID");
        lblNewLabel_1_1.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
        lblNewLabel_1_1.setBounds(10, 143, 81, 29);
        frame.getContentPane().add(lblNewLabel_1_1);
     // --- COUNTRY TEXTFIELDS ---
        NAME = new JTextField();
        NAME.setBounds(72, 99, 96, 22);
        frame.getContentPane().add(NAME);
        NAME.setColumns(10);
        
        ID = new JTextField();
        ID.setColumns(10);
        ID.setBounds(72, 146, 96, 24);
        frame.getContentPane().add(ID);
        
        
        	
        
        JLabel lblNewLabel_2 = new JLabel("CITY");
        lblNewLabel_2.setFont(new Font("Impact", Font.PLAIN, 16));
        lblNewLabel_2.setBounds(72, 374, 107, 22);
        frame.getContentPane().add(lblNewLabel_2);
        
        JLabel lblNewLabel_2_1 = new JLabel("NAME");
        lblNewLabel_2_1.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
        lblNewLabel_2_1.setBounds(10, 430, 107, 22);
        frame.getContentPane().add(lblNewLabel_2_1);
        
        JLabel lblNewLabel_2_2 = new JLabel("CITY ID");
        lblNewLabel_2_2.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
        lblNewLabel_2_2.setBounds(10, 477, 107, 22);
        frame.getContentPane().add(lblNewLabel_2_2);
        
        JLabel lblNewLabel_3 = new JLabel("COUNTRY ID");
        lblNewLabel_3.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
        lblNewLabel_3.setBounds(10, 524, 107, 29);
        frame.getContentPane().add(lblNewLabel_3);
     // Add City Button:
        JButton btnNewButton_1 = new JButton("ADD CITY");
        btnNewButton_1.setFont(new Font("Tw Cen MT Condensed Extra Bold", Font.PLAIN, 11));
        btnNewButton_1.setBackground(new Color(224, 255, 255));
        btnNewButton_1.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		try {
		             int cityId = Integer.parseInt(textField_3.getText().trim());      // CITY ID
		             String cityName = textField_2.getText().trim();                   // CITY NAME
		             int countryId = Integer.parseInt(textField_4.getText().trim());

		             City city = new City(cityId, cityName, "", countryId, 0);
		             CityDatabase.addCity(city);

		             JOptionPane.showMessageDialog(null, "city success"
		             		+ "fully added: " + cityName);

		         } catch (NumberFormatException ex) {
		             JOptionPane.showMessageDialog(null, "Please enter valid CITY ID .");
		         } catch (Exception ex) {
		             ex.printStackTrace(); // Which line has error, print it to the console:
		             JOptionPane.showMessageDialog(null, "Unexpected error: " + ex.getMessage());
		         
		    
		         }}
	

        	
        });
        btnNewButton_1.setBounds(10, 584, 107, 21);
        frame.getContentPane().add(btnNewButton_1);
        
        textField_2 = new JTextField();
        textField_2.setBounds(124, 432, 107, 20);
        frame.getContentPane().add(textField_2);
        textField_2.setColumns(10);
        
        textField_3 = new JTextField();
        textField_3.setBounds(124, 479, 107, 19);
        frame.getContentPane().add(textField_3);
        textField_3.setColumns(10);
        
        textField_4 = new JTextField();
        textField_4.setBounds(127, 529, 104, 19);
        frame.getContentPane().add(textField_4);
        textField_4.setColumns(10);
        
        JLabel lblNewLabel_4 = new JLabel("FOOD");
        lblNewLabel_4.setFont(new Font("Impact", Font.PLAIN, 16));
        lblNewLabel_4.setBounds(472, 41, 81, 25);
        frame.getContentPane().add(lblNewLabel_4);
        
        JLabel lblNewLabel_5 = new JLabel("NAME");
        lblNewLabel_5.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
        lblNewLabel_5.setBounds(390, 80, 96, 22);
        frame.getContentPane().add(lblNewLabel_5);
        
        JLabel lblNewLabel_5_1 = new JLabel("FOOD ID");
        lblNewLabel_5_1.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
        lblNewLabel_5_1.setBounds(390, 113, 96, 22);
        frame.getContentPane().add(lblNewLabel_5_1);
        
        JLabel lblNewLabel_5_1_1 = new JLabel("CITY ID");
        lblNewLabel_5_1_1.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
        lblNewLabel_5_1_1.setBounds(390, 146, 96, 22);
        frame.getContentPane().add(lblNewLabel_5_1_1);
        
       JLabel lblNewLabel_5_1_2 = new JLabel("DESCRIPTION");
       lblNewLabel_5_1_2.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
        lblNewLabel_5_1_2.setBounds(390, 181, 96, 22);
        frame.getContentPane().add(lblNewLabel_5_1_2);
//        / --- FOOD section ---
        // Labels and text fields for food
        // [similar as above, explained like: food name, id, city id, description...]

        JButton btnNewButton_2 = new JButton("ADD FOOD");
        btnNewButton_2.setFont(new Font("Tw Cen MT Condensed Extra Bold", Font.PLAIN, 11));
        btnNewButton_2.setBackground(new Color(224, 255, 255));
        btnNewButton_2.addActionListener(e -> {
        	try {
        	        String foodName = textField_5.getText().trim();
        	        String description = textField_8.getText().trim();
        	        int cityId = Integer.parseInt(textField_7.getText().trim());

        	        if (foodName.isEmpty()) {
        	            JOptionPane.showMessageDialog(null, "food name can not be null.");
        	            return;
        	        }

        	    //    This can be set to 0 if the database handles ID assignment automatically.      
        	        Food food = new Food(0, foodName, description, cityId);
        	        FoodDatabase.addFood(food);

        	        JOptionPane.showMessageDialog(null, "food successfuly added: " + foodName);

        	        // cleaning (optional)
        	        textField_5.setText("");
        	        textField_7.setText("");
        	        textField_8.setText("");

        	    } catch (NumberFormatException ex) {
        	        JOptionPane.showMessageDialog(null, "Enter valid CITY ID .");
        	    } catch (Exception ex) {
        	        ex.printStackTrace();
        	        JOptionPane.showMessageDialog(null, "An error: " + ex.getMessage());
        	    }
        	     	});

        btnNewButton_2.setBounds(390, 219, 106, 21);
        frame.getContentPane().add(btnNewButton_2);
        
        JLabel lblNewLabel_4_1 = new JLabel("PLACE");
        lblNewLabel_4_1.setFont(new Font("Impact", Font.PLAIN, 16));
        lblNewLabel_4_1.setBounds(472, 371, 81, 25);
        frame.getContentPane().add(lblNewLabel_4_1);
        
        JLabel lblNewLabel_5_2 = new JLabel("NAME");
        lblNewLabel_5_2.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
        lblNewLabel_5_2.setBounds(390, 430, 96, 22);
        frame.getContentPane().add(lblNewLabel_5_2);
        
        JLabel lblNewLabel_5_3 = new JLabel("DESCRIPTION");
        lblNewLabel_5_3.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
        lblNewLabel_5_3.setBounds(390, 477, 96, 22);
        frame.getContentPane().add(lblNewLabel_5_3);
        
        JLabel lblNewLabel_5_4 = new JLabel("CITY ID");
        lblNewLabel_5_4.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
        lblNewLabel_5_4.setBounds(390, 527, 96, 22);
        frame.getContentPane().add(lblNewLabel_5_4);
        
        textField_5 = new JTextField();
        textField_5.setColumns(10);
        textField_5.setBounds(482, 80, 96, 22);
        frame.getContentPane().add(textField_5);
        
        textField_6 = new JTextField();
        textField_6.setColumns(10);
        textField_6.setBounds(482, 112, 96, 22);
        frame.getContentPane().add(textField_6);
        
        textField_7 = new JTextField();
        textField_7.setColumns(10);
        textField_7.setBounds(482, 147, 96, 22);
        frame.getContentPane().add(textField_7);
        
        textField_8 = new JTextField();
        textField_8.setColumns(10);
        textField_8.setBounds(482, 182, 96, 22);
        frame.getContentPane().add(textField_8);
        
        textField_9 = new JTextField();
        textField_9.setColumns(10);
        textField_9.setBounds(482, 431, 96, 22);
        frame.getContentPane().add(textField_9);
        
        textField_10 = new JTextField();
        textField_10.setColumns(10);
        textField_10.setBounds(494, 478, 96, 22);
        frame.getContentPane().add(textField_10);
        
        textField_11 = new JTextField();
        textField_11.setColumns(10);
        textField_11.setBounds(482, 528, 96, 22);
        frame.getContentPane().add(textField_11);
        // --- PLACE section ---
        // Same logic for adding/deleting places using textField_9, 10, 11
        JButton btnNewButton_3 = new JButton("ADD PLACE");
        btnNewButton_3.setFont(new Font("Tw Cen MT Condensed Extra Bold", Font.PLAIN, 11));
        btnNewButton_3.setBackground(new Color(224, 255, 255));
        btnNewButton_3.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		    try {
        		        String placeName = textField_9.getText().trim();
        		        String description = textField_10.getText().trim();
        		        int cityId = Integer.parseInt(textField_11.getText().trim());

        		        if (placeName.isEmpty()) {
        		            JOptionPane.showMessageDialog(null, "place can not be null.");
        		            return;
        		        }

        		        PlaceToVisit place = new PlaceToVisit(0, placeName, description, cityId);
        		        PlaceToVisitDatabase.addPlace(place);

        		        JOptionPane.showMessageDialog(null, "place successfuly added: " + placeName);

        		        // Temizleme
        		        textField_9.setText("");
        		        textField_10.setText("");
        		        textField_11.setText("");

        		    } catch (NumberFormatException ex) {
        		        JOptionPane.showMessageDialog(null, "enter valid CITY ID .");
        		    } catch (Exception ex) {
        		        ex.printStackTrace();
        		        JOptionPane.showMessageDialog(null, "An error occured: " + ex.getMessage());
        		    }}
        		});

        btnNewButton_3.setBounds(520, 584, 106, 21);
        frame.getContentPane().add(btnNewButton_3);
        
        //adding a new country:
        JButton btnNewButton = new JButton("ADD COUNTRY");
        btnNewButton.setFont(new Font("Tw Cen MT Condensed Extra Bold", Font.PLAIN, 11));
        btnNewButton.setBackground(new Color(224, 255, 255));
        btnNewButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
  try {
        		            String countryName = NAME.getText().trim();
        		            int countryId = Integer.parseInt(ID.getText().trim());

        		            if (countryName.isEmpty()) {
        		                JOptionPane.showMessageDialog(null, "Country name can not be null.");
        		                return;
        		            }

        		            Country country = new Country(countryId+1,countryName);  // ✔ Yalnızca name
        		            CountryDatabase.addCountry(country);

        		            JOptionPane.showMessageDialog(null, "Country addition is successful: " + countryName);

        		        } catch (Exception ex) {
        		            ex.printStackTrace();
        		            JOptionPane.showMessageDialog(null, "An error: " + ex.getMessage());
        		        }
        		    }
        		});

        btnNewButton.setBounds(10, 216, 133, 23);
        frame.getContentPane().add(btnNewButton);
        //country delete button:
        JButton btnNewButton_41 = new JButton("C.DELETE");
        btnNewButton_41.setFont(new Font("Tw Cen MT Condensed Extra Bold", Font.PLAIN, 11));
        btnNewButton_41.setBackground(new Color(224, 255, 255));
        btnNewButton_41.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		 String nameToDelete = NAME.getText().trim();

        	        int confirm = JOptionPane.showConfirmDialog(null,
        	            "you want country '" + nameToDelete + "' to be deleted?",
        	            "accept",
        	            JOptionPane.YES_NO_OPTION);

        	        if (confirm == JOptionPane.YES_OPTION) {
        	        	CountryDatabase.deleteCountryByName(nameToDelete);
        	        	JOptionPane.showMessageDialog(null, nameToDelete + " deleted (if there any).");

                 JOptionPane.showMessageDialog(null, nameToDelete + " deleted (if there any).");
                 NAME.setText("");
            
        	        }}
        });
        btnNewButton_41.setBounds(153, 216, 89, 23);
        frame.getContentPane().add(btnNewButton_41);
        //food delete button:
        JButton DELETE = new JButton("DELETE");
        DELETE.setFont(new Font("Tw Cen MT Condensed Extra Bold", Font.PLAIN, 11));
        DELETE.setBackground(new Color(224, 255, 255));
        DELETE.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		  String foodNameToDelete = textField_5.getText().trim();  // Yemek adı girilen alan

        		    if (foodNameToDelete.isEmpty()) {
        		        JOptionPane.showMessageDialog(null, "Enter a food nama to delete.");
        		        return;
        		    }

        		    int confirm = JOptionPane.showConfirmDialog(null, 
        		        "Do you want food '" + foodNameToDelete + "' to be deleted ?", 
        		        "accept", 
        		        JOptionPane.YES_NO_OPTION);

        		    if (confirm == JOptionPane.YES_OPTION) {
        		        FoodDatabase.deleteFood(foodNameToDelete);
        		        JOptionPane.showMessageDialog(null, foodNameToDelete + " deleted (if there is).");

        		        // Alanı temizle (isteğe bağlı)
        		        textField_5.setText("");
        		    } 	}
        });
        DELETE.setBounds(520, 218, 89, 23);
        frame.getContentPane().add(DELETE);
        
        JButton btnNewButton_4 = new JButton("DELETE PLACE");
        btnNewButton_4.setFont(new Font("Tw Cen MT Condensed Extra Bold", Font.PLAIN, 11));
        btnNewButton_4.setBackground(new Color(224, 255, 255));
        btnNewButton_4.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		    String placeNameToDelete = textField_9.getText().trim();

        		    if (placeNameToDelete.isEmpty()) {
        		        JOptionPane.showMessageDialog(null, "Enter a place name to delete.");
        		        return;
        		    }

        		    int confirm = JOptionPane.showConfirmDialog(null, 
        		        "you want this place '" + placeNameToDelete + "' to be deleted ?", 
        		        "accept", 
        		        JOptionPane.YES_NO_OPTION);

        		    if (confirm == JOptionPane.YES_OPTION) {
        		    	PlaceToVisitDatabase.deletePlaceByName(placeNameToDelete);
        		        JOptionPane.showMessageDialog(null, placeNameToDelete + " deleted (if there is).");

        		        textField_9.setText("");
        		    }
        	}
        });
        btnNewButton_4.setBounds(390, 583, 123, 23);
        frame.getContentPane().add(btnNewButton_4);
        // delete button for city and some conditions:
        JButton btnNewButton_5 = new JButton("DELETE CITY");
        btnNewButton_5.setFont(new Font("Tw Cen MT Condensed Extra Bold", Font.PLAIN, 11));
        btnNewButton_5.setBackground(new Color(224, 255, 255));
        btnNewButton_5.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		    String cityNameToDelete = textField_2.getText().trim();

        		    if (cityNameToDelete.isEmpty()) {
        		        JOptionPane.showMessageDialog(null, "enter city name to delete.");
        		        return;
        		    }

        		    int confirm = JOptionPane.showConfirmDialog(null, 
        		        "you want this city '" + cityNameToDelete + "' to be deleted?", 
        		        "accept", 
        		        JOptionPane.YES_NO_OPTION);

        		    if (confirm == JOptionPane.YES_OPTION) {
        		        CityDatabase.deleteCityByName(cityNameToDelete);
        		        JOptionPane.showMessageDialog(null, cityNameToDelete + " deleted (if there any).");

        		        textField_2.setText("");
        		
        		        // Delete buttons for Country, City, Food, Place - similar format
        		    }
        	}
        });
        btnNewButton_5.setBounds(127, 583, 123, 23);
        frame.getContentPane().add(btnNewButton_5);
        frame.setVisible(true);
     
}}