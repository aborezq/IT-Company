/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.final_project_it;

/**
 *
 * @author MSI
 */
import java.io.Serializable;
public abstract class Employee extends Person implements Serializable {
    private double basicSalary;
    public static double liveExpensive = 0.08;
    private String hireDate;

    public Employee() {
    }

    public Employee(String name, int id, String address, String phone, String email, String gender,
                    double basicSalary, String hireDate) {
        super(name, id, address, phone, email, gender);
        this.basicSalary = basicSalary;
        this.hireDate = hireDate;
    }

    // Getters and Setters

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public String getHireDate() {
        return hireDate;
    }

    public void setHireDate(String hireDate) {
        this.hireDate = hireDate;
    }

    // Abstract method to calculate salary
    public abstract double getSalary();

    @Override
    public String toString() {
        return super.toString() +
                "\nEmployee Details: " +
                "Basic Salary: " + basicSalary +
                ", Living Expenses: " + liveExpensive +
                ", Hire Date: " + hireDate;
    }
}
