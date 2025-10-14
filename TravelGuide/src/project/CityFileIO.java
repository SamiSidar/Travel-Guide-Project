package project;

import javax.swing.*;
import java.io.*;
import java.util.*;

public class CityFileIO {

    // Şehrin dışa akatrımı
    public static void exportCitiesToFile(List<City> cityList, File file) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (City city : cityList) {
                String line = city.getId() + "," + city.getName() + "," + city.getDescription() + "," + city.getCountryId() + "," + city.getRating();
                writer.write(line);
                writer.newLine();
            }
            JOptionPane.showMessageDialog(null, "Cities successfully exported.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error during export: " + e.getMessage());
        }
    }

    // Şehrin dışa aktarımı
    public static void importCitiesFromFile(File file) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String description = parts[2];
                    int countryId = Integer.parseInt(parts[3]);
                    int rating = Integer.parseInt(parts[4]);
                    City newCity = new City(id, name, description, countryId, rating);
                    CityDatabase.addCity(newCity);
                }
            }
            JOptionPane.showMessageDialog(null, "Cities successfuly imported.");
        } catch (IOException | NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "error during import: " + e.getMessage());
        }
    }

    // Yemeğin dışa aktarımı
    public static void exportFoodsToFile(List<Food> foodList, File file) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (Food food : foodList) {
                String line = food.getId() + "," + food.getName() + "," + food.getDescription() + "," + food.getCityId();
                writer.write(line);
                writer.newLine();
            }
            JOptionPane.showMessageDialog(null, "Foods succcessfuly exported.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error during export: " + e.getMessage());
        }
    }

    // Yemeğin dışa aktarımı
    public static void importFoodsFromFile(File file) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String description = parts[2];
                    int cityId = Integer.parseInt(parts[3]);
                    Food newFood = new Food(id, name, description, cityId);
                    FoodDatabase.addFood(newFood);
                }
            }
            JOptionPane.showMessageDialog(null, "Foods successfuly imported.");
        } catch (IOException | NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error during import: " + e.getMessage());
        }
    }

    // Yerlerin dışa aktarımı
    public static void exportPlacesToFile(List<PlaceToVisit> placeList, File file) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (PlaceToVisit place : placeList) {
                String line = place.getId() + "," + place.getName() + "," + place.getDescription() + "," + place.getCityId();
                writer.write(line);
                writer.newLine();
            }
            JOptionPane.showMessageDialog(null, "Places successfuly exported.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error during export: " + e.getMessage());
        }
    }

    // Yerlerin içe aktarımı
    public static void importPlacesFromFile(File file) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String description = parts[2];
                    int cityId = Integer.parseInt(parts[3]);
                    PlaceToVisit newPlace = new PlaceToVisit(id, name, description, cityId);
                    PlaceToVisitDatabase.addPlace(newPlace);
                }
            }
            JOptionPane.showMessageDialog(null, "Places successfuly imported.");
        } catch (IOException | NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "error during export: " + e.getMessage());
        }
    }

    // Dosya seçimi
    public static void showExportDialog(String type) {
        JFileChooser chooser = new JFileChooser();
        int option = chooser.showSaveDialog(null);
        if (option == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            switch (type) {
                case "city": exportCitiesToFile(CityDatabase.getAllCities(), file); break;
                case "food": exportFoodsToFile(FoodDatabase.getAllFoods(), file); break;
                case "place": exportPlacesToFile(PlaceToVisitDatabase.getAllPlaces(), file); break;
            }
        }
    }
    // Aktarılacak dosyanın türü-city,food,place
    public static void showImportDialog(String type) {
        JFileChooser chooser = new JFileChooser();
        int option = chooser.showOpenDialog(null);
        if (option == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            switch (type) {
                case "city": importCitiesFromFile(file); break;
                case "food": importFoodsFromFile(file); break;
                case "place": importPlacesFromFile(file); break;
            }
        }
    }
}
