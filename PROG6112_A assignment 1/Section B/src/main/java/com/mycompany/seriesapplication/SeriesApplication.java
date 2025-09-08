/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.seriesapplication;

import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class SeriesApplication {
    private static Scanner scanner = new Scanner(System.in);
    private static SeriesManager seriesManager = new SeriesManager();
    
    public static void main(String[] args) {
        displayWelcome();
        
        // Check if user wants to launch menu
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String input = scanner.nextLine();
        
        if (!input.equals("1")) {
            System.out.println("Exiting application...");
            return;
        }
        
        showMainMenu();
    }
    
    private static void displayWelcome() {
        System.out.println("================================================");
        System.out.println("            LATEST SERIES - 2025");
        System.out.println("            ***********************");
        System.out.println("================================================");
    }
    
    private static void showMainMenu() {
        int choice;
        do {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");
            System.out.print("Enter your choice: ");
            
            while (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number (1-6).");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    seriesManager.captureSeries();
                    break;
                case 2:
                    seriesManager.searchSeries();
                    break;
                case 3:
                    seriesManager.updateSeries();
                    break;
                case 4:
                    seriesManager.deleteSeries();
                    break;
                case 5:
                    seriesManager.seriesReport();
                    break;
                case 6:
                    System.out.println("Exiting application...");
                    return;
                default:
                    System.out.println("Invalid choice. Please select 1-6.");
            }
            
            // Ask if user wants to continue
            System.out.print("\nEnter (1) to launch menu or any other key to exit: ");
            String continueInput = scanner.nextLine();
            if (!continueInput.equals("1")) {
                break;
            }
            
        } while (choice != 6);
    }
}
