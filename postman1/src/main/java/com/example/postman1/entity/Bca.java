package com.example.postman1.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Bca {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int days;
    private String spent_for;
    private int spent_cost;

    public Bca() {
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public String getSpent_for() {
        return spent_for;
    }

    public void setSpent_for(String spent_for) {
        this.spent_for = spent_for;
    }

    public int getSpent_cost() {
        return spent_cost;
    }

    public void setSpent_cost(int spent_cost) {
        this.spent_cost = spent_cost;
    }

    public Bca(int days, String spent_for, int spent_cost) {
        this.days = days;
        this.spent_for = spent_for;
        this.spent_cost = spent_cost;
    }

    @Override
    public String toString() {
        return "Bca{" +
                "days=" + days +
                ", spent_for='" + spent_for + '\'' +
                ", spent_cost=" + spent_cost +
                '}';
    }
}
