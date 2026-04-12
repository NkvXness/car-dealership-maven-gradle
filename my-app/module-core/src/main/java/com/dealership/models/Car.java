package com.dealership.models;

import java.util.Objects;

/**
 * Класс, представляющий автомобиль в автосалоне
 */
public class Car {
    private String id;
    private String brand;        // Марка
    private String model;        // Модель
    private int year;            // Год выпуска
    private double price;        // Цена
    private String color;        // Цвет
    private boolean available;   // Доступен ли для продажи

    public Car(String id, String brand, String model, int year, double price, String color) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.color = color;
        this.available = true;
    }

    // Геттеры и сеттеры
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return Objects.equals(id, car.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Автомобиль{" +
                "ID='" + id + '\'' +
                ", Марка='" + brand + '\'' +
                ", Модель='" + model + '\'' +
                ", Год=" + year +
                ", Цена=" + price + " BYN" +
                ", Цвет='" + color + '\'' +
                ", Доступен=" + (available ? "Да" : "Нет") +
                '}';
    }
}