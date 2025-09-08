/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employmentmanagementsystem;

/**
 *
 * @author RC_Student_lab
 */
public class Manager extends Employee {

   private final int teamSize;
    private final String projectName;
    
    public Manager(int id, String name, String department, double baseSalary, 
                  int teamSize, String projectName) {
        super(id, name, department, baseSalary); // Call to parent constructor
        this.teamSize = teamSize;
        this.projectName = projectName;
    }
    
    public int getTeamSize() { return teamSize; }
    
    public String getProjectName() { return projectName; }
    
    // Override displayInfo to include manager-specific details (Polymorphism)
    @Override
    public void displayInfo() {
        System.out.printf("| %-4d | %-15s | %-12s | $%-9.2f | $%-7.2f | %-4d | %-7s | %-8d | %-15s | %-18s | %-10s |%n",
                getId(), getName(), getDepartment(), getBaseSalary(), getBonus(), 
                getCoffeeVouchers(), isTargetAchieved() ? "Yes" : "No",
                teamSize, projectName, "N/A", "N/A");
    }
}