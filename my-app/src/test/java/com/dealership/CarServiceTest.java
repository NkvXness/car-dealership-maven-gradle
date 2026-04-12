package com.dealership;

import com.dealership.models.Car;
import com.dealership.services.CarService;
import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import java.util.List;

public class CarServiceTest {
    private CarService carService;

    @Before
    public void setUp() {
        carService = new CarService();
    }

    @Test
    public void testGetAllCarsNotEmpty() {
        List<Car> cars = carService.getAllCars();
        assertFalse(cars.isEmpty());
    }

    @Test
    public void testFindCarsByBrandToyota() {
        List<Car> toyotas = carService.findCarsByBrand("Toyota");
        assertEquals(2, toyotas.size());
    }

    @Test
    public void testFindCarsByBrandCaseInsensitive() {
        List<Car> cars = carService.findCarsByBrand("toyota");
        assertFalse(cars.isEmpty());
    }

    @Test
    public void testFindCarsByBrandNotFound() {
        List<Car> cars = carService.findCarsByBrand("Ferrari");
        assertTrue(cars.isEmpty());
    }

    @Test
    public void testGetCarById() {
        Car car = carService.getCarById("1");
        assertNotNull(car);
        assertEquals("Toyota", car.getBrand());
    }

    @Test
    public void testGetCarByIdNotFound() {
        Car car = carService.getCarById("999");
        assertNull(car);
    }

    @Test
    public void testGetAllBrands() {
        List<String> brands = carService.getAllBrands();
        assertTrue(brands.contains("Toyota"));
        assertTrue(brands.contains("BMW"));
    }
}