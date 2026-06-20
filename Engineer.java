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
public class Engineer extends Employee implements Serializable {
    private int completedProjects;
    private int department;
    private int projectsOrder;

    public Engineer() {
    }

    public Engineer(String name, int id, String address, String phone, String email, String gender,
                    double basicSalary, String hireDate, int completedProjects, int department) {
        super(name, id, address, phone, email, gender, basicSalary, hireDate);
        this.completedProjects = completedProjects;
        this.department = department;
    }

    //copy Constructor
    public Engineer(Engineer other) {
        super(other.getName(), other.getId(), other.getAddress(), other.getPhone(), other.getEmail(), other.getGender(),
                other.getBasicSalary(), other.getHireDate());
        this.completedProjects = other.completedProjects;
        this.department = other.department;
        this.projectsOrder = other.projectsOrder;
    }

    // Getters and Setters
    public int getCompletedProjects() {
        return completedProjects;
    }

    public void setCompletedProjects(int completedProjects) {
        this.completedProjects = completedProjects;
        completedProjects++;
    }

    public int getDepartment() {
        return department;
    }

    public void setDepartment(int department) {
        this.department = department;
    }
    public void increaseProjectsOrder() {
        completedProjects++;
    }

    public void decreaseProjectsOrder() {
        completedProjects--;
    }

    // Override abstract method to calculate salary
    @Override
    public double getSalary() {
        double addition = super.liveExpensive * getBasicSalary();
        return addition + (getCompletedProjects() * 25) + getBasicSalary();
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nEngineer Details: " +
                "Completed Projects: " + completedProjects +
                ", Department: " + (department == 1 ? "Design" : "Programming");
    }
}
