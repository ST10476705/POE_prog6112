/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.seriesapplication;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
class SeriesManager {
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void captureSeries() {
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("***********");
        
        // Get series ID
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();
        
        // Check if series ID already exists
        for (SeriesModel series : seriesList) {
            if (series.seriesId.equals(id)) {
                System.out.println("Series with ID " + id + " already exists!");
                return;
            }
        }
        
        // Get series name
        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();
        
        // Get age restriction with validation
        String age = getValidAgeRestriction();
        
        // Get number of episodes
        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodes = scanner.nextLine();
        
        // Create and add the new series
        SeriesModel newSeries = new SeriesModel(id, name, age, episodes);
        seriesList.add(newSeries);
        
        System.out.println("Series processed successfully!!!");
    }
    
    public void searchSeries() {
        System.out.print("\nEnter the series id to search: ");
        String searchId = scanner.nextLine();
        
        boolean found = false;
        for (SeriesModel series : seriesList) {
            if (series.seriesId.equals(searchId)) {
                System.out.println("-------------------------");
                System.out.println("SERIES ID: " + series.seriesId);
                System.out.println("SERIES NAME: " + series.seriesName);
                System.out.println("SERIES AGE RESTRICTION: " + series.seriesAge);
                System.out.println("SERIES NUMBER OF EPISODES: " + series.seriesNumberOfEpisodes);
                System.out.println("-------------------------");
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("-----------------------");
            System.out.println("Series with Series Id: " + searchId + " was not found!");
            System.out.println("-----------------------");
        }
    }
    
    public void updateSeries() {
        System.out.print("\nEnter the series id to update: ");
        String updateId = scanner.nextLine();
        
        boolean found = false;
        for (SeriesModel series : seriesList) {
            if (series.seriesId.equals(updateId)) {
                // Get updated information
                System.out.print("Enter the series name: ");
                series.seriesName = scanner.nextLine();
                
                // Get age restriction with validation
                series.seriesAge = getValidAgeRestriction();
                
                System.out.print("Enter the number of episodes: ");
                series.seriesNumberOfEpisodes = scanner.nextLine();
                
                System.out.println("Series updated successfully!");
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("Series with Series Id: " + updateId + " was not found!");
        }
    }
    
    public void deleteSeries() {
        System.out.print("\nEnter the series id to delete: ");
        String deleteId = scanner.nextLine();
        
        boolean found = false;
        Iterator<SeriesModel> iterator = seriesList.iterator();
        while (iterator.hasNext()) {
            SeriesModel series = iterator.next();
            if (series.seriesId.equals(deleteId)) {
                System.out.print("Are you sure you want to delete series " + deleteId + " from the system? Yes (y) to delete: ");
                String confirmation = scanner.nextLine();
                
                if (confirmation.equalsIgnoreCase("y")) {
                    iterator.remove();
                    System.out.println("---Series with Series Id: " + deleteId + " WAS deleted!");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("Series with Series Id: " + deleteId + " was not found!");
        }
    }
    
    public void seriesReport() {
        System.out.println("\nSeries Report - 2025");
        System.out.println("====================");
        
        if (seriesList.isEmpty()) {
            System.out.println("No series data available.");
        } else {
            for (int i = 0; i < seriesList.size(); i++) {
                SeriesModel series = seriesList.get(i);
                System.out.println("Series " + (i + 1));
                System.out.println("-----------------------");
                System.out.println("SERIES ID: " + series.seriesId);
                System.out.println("SERIES NAME: " + series.seriesName);
                System.out.println("SERIES AGE RESTRICTION: " + series.seriesAge);
                System.out.println("NUMBER OF EPISODES: " + series.seriesNumberOfEpisodes);
                System.out.println("-----------------------");
            }
        }
    }
    
    // Helper method to get valid age restriction
    private String getValidAgeRestriction() {
        String age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            
            if (!isNumeric(age)) {
                System.out.println("You have entered an incorrect series age, ages is from 2-18!!!");
                System.out.print("Please re-enter the series age >> ");
                continue;
            }
            
            int ageValue = Integer.parseInt(age);
            if (ageValue < 2 || ageValue > 18) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
            } else {
                break;
            }
        }
        return age;
    }
    
    // Helper method to check if a string is numeric
    private boolean isNumeric(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}