package com.dealership.models;

import java.util.Objects;

/**
 * Класс, представляющий клиента автосалона
 */
public class Client {
    private String id;
    private String name;         // ФИО
    private String phone;        // Телефон
    private String email;        // Email
    private double budget;       // Бюджет

    public Client(String id, String name, String phone, String email, double budget) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.budget = budget;
    }

    // Геттеры и сеттеры
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Client client = (Client) o;
        return Objects.equals(id, client.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Клиент{" +
                "ID='" + id + '\'' +
                ", ФИО='" + name + '\'' +
                ", Телефон='" + phone + '\'' +
                ", Email='" + email + '\'' +
                ", Бюджет=" + budget + " BYN" +
                '}';
    }
}