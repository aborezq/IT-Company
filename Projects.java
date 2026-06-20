/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.final_project_it;

/**
 *
 * @author MSI
 */
import java.io.*;

public class Projects implements Serializable {
    private String projectType;
    private int projectId;
    private String projectDate;
    private int department;
    private Engineer engineer;
    private Customers customer;

    public Projects() {
    }

    public Projects(String projectType, int projectId, String projectDate, int department, Engineer engineer, Customers customer) {
        this.projectType = projectType;
        this.projectId = projectId;
        this.projectDate = projectDate;
        this.department = department;
        this.engineer = engineer;
        this.customer = customer;
    }

    // Getters and Setters

    public String getProjectType() {
        return projectType;
    }

    public void setProjectType(String projectType) {
        this.projectType = projectType;
    }

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public String getProjectDate() {
        return projectDate;
    }

    public void setProjectDate(String projectDate) {
        this.projectDate = projectDate;
    }

    public int getDepartment() {
        return department;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public Engineer getEngineer() {
        return engineer;
    }

    public void setEngineer(Engineer engineer) {
        this.engineer = engineer;
    }

    public Customers getCustomer() {
        return customer;
    }

    public void setCustomer(Customers customer) {
        this.customer = customer;
    }

    @Override
    public String toString() {
        return "Project Details: " +
                "Type: " + projectType +
                ", ID: " + projectId +
                ", Date: " + projectDate +
                ", Department: " + (department == 1 ? "Design" : "Programming") +
                ", Engineer: " + engineer.getName() +
                ", Customer: " + customer.getName();
    }
}
