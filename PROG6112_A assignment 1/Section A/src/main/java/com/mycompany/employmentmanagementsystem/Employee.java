/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employmentmanagementsystem;

/**
 *
 * @author RC_Student_lab
 */
class Employee {
    private final int id;
    private final String name;
    private final String department;
    private final double baseSalary;
    private double bonus;
    private int coffeeVouchers;
    private boolean targetAchieved;
    
    // Constructor
    public Employee(int id, String name, String department, double baseSalary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.baseSalary = baseSalary;
        this.bonus = 0;
        this.coffeeVouchers = 0;
        this.targetAchieved = false;
    }
    
    // Getters and setters for information hiding
    public int getId() { return id; }
    
    public String getName() { return name; }
    
    public String getDepartment() { return department; }
    
    public double getBaseSalary() { return baseSalary; }
    
    public double getBonus() { return bonus; }
    public void setBonus(double bonus) { this.bonus = bonus; }
    
    public int getCoffeeVouchers() { return coffeeVouchers; }
    public void setCoffeeVouchers(int coffeeVouchers) { this.coffeeVouchers = coffeeVouchers; }
    
    public boolean isTargetAchieved() { return targetAchieved; }
    public void setTargetAchieved(boolean targetAchieved) { 
        this.targetAchieved = targetAchieved; 
        if (targetAchieved) {
            this.bonus = this.baseSalary * 0.2; // 20% bonus
            this.coffeeVouchers += 10; // 10 free coffees for the month
        }
    }
    
    public double getTotalSalary() {
        return baseSalary + bonus;
    }
    
    // Method to display employee information
    public void displayInfo() {
        System.out.printf("| %-4d | %-15s | %-12s | $%-9.2f | $%-7.2f | %-4d | %-7s |%n",
                id, name, department, baseSalary, bonus, coffeeVouchers, 
                targetAchieved ? "Yes" : "No");
    }
}