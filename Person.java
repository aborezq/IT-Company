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
public class Person implements Serializable {
    private String name;
    private int id;
    private String address;
    private String phone;
    private String email;
    private String gender;
    public Person() {
        // Default constructor
    }
    public Person(String name, int id, String address, String phone, String email, String gender) {
        this.name = name;
        this.id = id;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
    }
    // Mutators and Accessors
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
    @Override
    public String toString() {
        return "Person Details:" +
                "\nName: " + name +
                "\nID: " + id +
                "\nAddress: " + address +
                "\nPhone: " + phone +
                "\nEmail: " + email +
                "\nGender: " + gender;
    }
}
