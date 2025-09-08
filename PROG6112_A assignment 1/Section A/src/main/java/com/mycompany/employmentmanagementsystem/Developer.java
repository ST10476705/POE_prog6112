/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employmentmanagementsystem;

/**
 *
 * @author RC_Student_lab
 */
class Developer extends Employee {
    private final String programmingLanguage;
    private int bugsFixed;
    
    public Developer(int id, String name, String department, double baseSalary, 
                    String programmingLanguage, int bugsFixed) {
        super(id, name, department, baseSalary); // Call to parent constructor
        this.programmingLanguage = programmingLanguage;
        this.bugsFixed = bugsFixed;
    }
    
    public String getProgrammingLanguage() { return programmingLanguage; }
    
    public int getBugsFixed() { return bugsFixed; }
    public void setBugsFixed(int bugsFixed) { this.bugsFixed = bugsFixed; }
    
    // Override displayInfo to include developer-specific details (Polymorphism)
    @Override
    public void displayInfo() {
        System.out.printf("| %-4d | %-15s | %-12s | $%-9.2f | $%-7.2f | %-4d | %-7s | %-8s | %-15s | %-18s | %-10d |%n",
                getId(), getName(), getDepartment(), getBaseSalary(), getBonus(), 
                getCoffeeVouchers(), isTargetAchieved() ? "Yes" : "No",
                "N/A", "N/A", programmingLanguage, bugsFixed);
    }
}
