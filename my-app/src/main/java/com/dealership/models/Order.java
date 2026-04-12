package com.dealership.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Класс, представляющий заказ (сделку) в автосалоне
 */
public class Order {
    private String id;
    private Client client;              // Клиент
    private Car car;                    // Автомобиль
    private LocalDateTime orderDate;    // Дата заказа
    private String status;              // Статус заказа (новый, подтвержден, завершен)

    public Order(String id, Client client, Car car) {
        this.id = id;
        this.client = client;
        this.car = car;
        this.orderDate = LocalDateTime.now();
        this.status = "Новый";
    }

    // Геттеры и сеттеры
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(id, order.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        return "Заказ{" +
                "ID='" + id + '\'' +
                ", Клиент=" + client.getName() +
                ", Автомобиль=" + car.getBrand() + " " + car.getModel() +
                ", Дата=" + orderDate.format(formatter) +
                ", Статус='" + status + '\'' +
                '}';
    }
}