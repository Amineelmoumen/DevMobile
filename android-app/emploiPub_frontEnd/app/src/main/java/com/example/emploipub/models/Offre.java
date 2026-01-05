package com.example.emploipub.models;

import java.io.Serializable;

public class Offre implements Serializable {
    private int id;
    private String title;
    private String description;
    private String company;
    private String city;
    private String salary;
    private String deadline;

    public Offre(int id, String title, String description, String company, String city, String salary, String deadline) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.company = company;
        this.city = city;
        this.salary = salary;
        this.deadline = deadline;
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCompany() { return company; }
    public String getCity() { return city; }
    public String getSalary() { return salary; }
    public String getDeadline() { return deadline; }

    // Setters (optionnels mais recommandés)
    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setCompany(String company) { this.company = company; }
    public void setCity(String city) { this.city = city; }
    public void setSalary(String salary) { this.salary = salary; }
    public void setDeadline(String deadline) { this.deadline = deadline; }

    @Override
    public String toString() {
        return title + " - " + company;
    }
}