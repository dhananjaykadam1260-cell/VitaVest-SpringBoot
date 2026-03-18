package com.example.vitavest.model;

import jakarta.persistence.*;

@Entity
@Table(name = "plans")
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "plan_name")
    private String planName;

    private Double price;

    @Column(name = "duration_days")
    private Integer durationDays;

    private String description;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Integer getDurationDays() { return durationDays; }
    public void setDurationDays(Integer durationDays) { this.durationDays = durationDays; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}