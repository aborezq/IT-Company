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
public class Manager extends Employee implements Serializable{
    private double managerBonus;
//    double  a = liveExpensive;
    public Manager() {
    }

    public Manager(String name, int id, String address, String phone, String email, String gender,
                   double basicSalary, String hireDate, double managerBonus) {
        super(name, id, address, phone, email, gender, basicSalary, hireDate);
        this.managerBonus = managerBonus;
    }

    // Getters and Setters

    public double getManagerBonus() {
        return managerBonus;
    }

    public void setManagerBonus(double managerBonus) {
        this.managerBonus = managerBonus;
    }

    // Override abstract method to calculate salary
    // لما تعمل ابستراكت بالمشروع بتروح للابن الي مربوط بالاب وبتقله اوفررايد وبتحط الكود المطلوب
    @Override
    public double getSalary() {
        double addition = super.liveExpensive * getBasicSalary();
        return addition + getBasicSalary() + getManagerBonus();
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Manager Bonus: " + managerBonus;
    }

}