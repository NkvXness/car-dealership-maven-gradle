package com.dealership.services;

import com.dealership.models.Car;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Сервис для работы с автомобилями
 */
public class CarService {
    private List<Car> cars;

    public CarService() {
        this.cars = new ArrayList<>();
        initializeCars();
    }

    /**
     * Инициализация тестовых данных
     */
    private void initializeCars() {
        cars.add(new Car("1", "Toyota", "Camry", 2023, 118000, "Черный"));
        cars.add(new Car("2", "BMW", "X5", 2023, 191000, "Белый"));
        cars.add(new Car("3", "Mercedes", "E-Class", 2022, 180000, "Серебристый"));
        cars.add(new Car("4", "Toyota", "RAV4", 2023, 111000, "Синий"));
        cars.add(new Car("5", "Audi", "A4", 2023, 138000, "Черный"));
        cars.add(new Car("6", "BMW", "3 Series", 2022, 142000, "Белый"));
        cars.add(new Car("7", "Lada", "Vesta", 2023, 70000, "Красный"));
        cars.add(new Car("8", "Hyundai", "Solaris", 2023, 86000, "Серый"));
    }

    /**
     * Поиск автомобилей по марке
     * @param brand марка автомобиля
     * @return список найденных автомобилей
     */
    public List<Car> findCarsByBrand(String brand) {
        return cars.stream()
                .filter(car -> car.getBrand().equalsIgnoreCase(brand))
                .collect(Collectors.toList());
    }

    /**
     * Получить все автомобили
     * @return список всех автомобилей
     */
    public List<Car> getAllCars() {
        return new ArrayList<>(cars);
    }

    /**
     * Получить доступные автомобили
     * @return список доступных автомобилей
     */
    public List<Car> getAvailableCars() {
        return cars.stream()
                .filter(Car::isAvailable)
                .collect(Collectors.toList());
    }

    /**
     * Добавить автомобиль
     * @param car автомобиль для добавления
     */
    public void addCar(Car car) {
        cars.add(car);
    }

    /**
     * Получить автомобиль по ID
     * @param id идентификатор автомобиля
     * @return автомобиль или null
     */
    public Car getCarById(String id) {
        return cars.stream()
                .filter(car -> car.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    /**
     * Получить все уникальные марки
     * @return список марок
     */
    public List<String> getAllBrands() {
        return cars.stream()
                .map(Car::getBrand)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }
}