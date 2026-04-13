package com.dealership;

import com.dealership.models.Car;
import com.dealership.models.Client;
import com.dealership.models.Order;
import com.dealership.services.CarService;
import com.dealership.services.ClientService;
import org.fusesource.jansi.AnsiConsole;
import static org.fusesource.jansi.Ansi.*;
import static org.fusesource.jansi.Ansi.Color.*;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static CarService carService = new CarService();
    private static ClientService clientService = new ClientService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        AnsiConsole.systemInstall();
        System.out.println(ansi().fg(YELLOW).bold().a("===========================================").reset());
        System.out.println(ansi().fg(YELLOW).bold().a("  Добро пожаловать в лучший Автосалон!").reset());
        System.out.println(ansi().fg(YELLOW).bold().a("===========================================").reset());
        System.out.println();

        boolean running = true;
        while (running) {
            showMenu();
            int choice = getIntInput();
            switch (choice) {
                case 1: showAllCars(); break;
                case 2: searchCarsByBrand(); break;
                case 3: showAllClients(); break;
                case 4: filterClientsByBudget(); break;
                case 5: createOrder(); break;
                case 0:
                    running = false;
                    System.out.println(ansi().fg(GREEN).a("Спасибо за использование программы. До свидания!").reset());
                    break;
                default:
                    System.out.println(ansi().fg(RED).a("Неверный выбор. Попробуйте снова.").reset());
            }
            System.out.println();
        }
        AnsiConsole.systemUninstall();
        scanner.close();
    }

    private static void showMenu() {
        System.out.println(ansi().fg(CYAN).bold().a("--- МЕНЮ ---").reset());
        System.out.println("1. Показать все автомобили");
        System.out.println("2. Поиск автомобилей по марке");
        System.out.println("3. Показать всех клиентов");
        System.out.println("4. Фильтрация клиентов по бюджету");
        System.out.println("5. Создать заказ");
        System.out.println("0. Выход");
        System.out.print(ansi().fg(CYAN).a("Ваш выбор: ").reset());
    }

    private static void showAllCars() {
        System.out.println(ansi().fg(YELLOW).bold().a("\n=== СПИСОК ВСЕХ АВТОМОБИЛЕЙ ===").reset());
        List<Car> cars = carService.getAllCars();
        if (cars.isEmpty()) {
            System.out.println(ansi().fg(RED).a("Список автомобилей пуст.").reset());
        } else {
            for (Car car : cars) {
                System.out.println(ansi().fg(GREEN).a(car.toString()).reset());
            }
        }
    }

    private static void searchCarsByBrand() {
        System.out.println(ansi().fg(YELLOW).bold().a("\n=== ПОИСК АВТОМОБИЛЕЙ ПО МАРКЕ ===").reset());
        List<String> brands = carService.getAllBrands();
        System.out.println("Доступные марки: " + ansi().fg(CYAN).a(String.join(", ", brands)).reset());
        System.out.print("Введите марку автомобиля: ");
        scanner.nextLine();
        String brand = scanner.nextLine();
        List<Car> foundCars = carService.findCarsByBrand(brand);
        if (foundCars.isEmpty()) {
            System.out.println(ansi().fg(RED).a("Автомобили марки '" + brand + "' не найдены.").reset());
        } else {
            System.out.println("Найдено автомобилей: " + ansi().fg(GREEN).a(String.valueOf(foundCars.size())).reset());
            for (Car car : foundCars) {
                System.out.println(ansi().fg(GREEN).a(car.toString()).reset());
            }
        }
    }

    private static void showAllClients() {
        System.out.println(ansi().fg(YELLOW).bold().a("\n=== СПИСОК ВСЕХ КЛИЕНТОВ ===").reset());
        List<Client> clients = clientService.getAllClients();
        if (clients.isEmpty()) {
            System.out.println(ansi().fg(RED).a("Список клиентов пуст.").reset());
        } else {
            for (Client client : clients) {
                System.out.println(ansi().fg(GREEN).a(client.toString()).reset());
            }
        }
    }

    private static void filterClientsByBudget() {
        System.out.println(ansi().fg(YELLOW).bold().a("\n=== ФИЛЬТРАЦИЯ КЛИЕНТОВ ПО БЮДЖЕТУ ===").reset());
        System.out.print("Введите минимальный бюджет (BYN): ");
        scanner.nextLine();
        try {
            double minBudget = Double.parseDouble(scanner.nextLine());
            List<Client> filteredClients = clientService.filterClientsByBudget(minBudget);
            if (filteredClients.isEmpty()) {
                System.out.println(ansi().fg(RED).a("Клиентов с бюджетом >= " + minBudget + " BYN не найдено.").reset());
            } else {
                System.out.println("Найдено клиентов: " + ansi().fg(GREEN).a(String.valueOf(filteredClients.size())).reset());
                for (Client client : filteredClients) {
                    System.out.println(ansi().fg(GREEN).a(client.toString()).reset());
                }
            }
        } catch (NumberFormatException e) {
            System.out.println(ansi().fg(RED).a("Ошибка: введите корректное числовое значение.").reset());
        }
    }

    private static void createOrder() {
        System.out.println(ansi().fg(YELLOW).bold().a("\n=== СОЗДАНИЕ ЗАКАЗА ===").reset());
        scanner.nextLine();
        System.out.print("Введите ID клиента: ");
        String clientId = scanner.nextLine();
        Client client = clientService.getClientById(clientId);
        if (client == null) {
            System.out.println(ansi().fg(RED).a("Клиент с ID '" + clientId + "' не найден.").reset());
            return;
        }
        System.out.print("Введите ID автомобиля: ");
        String carId = scanner.nextLine();
        Car car = carService.getCarById(carId);
        if (car == null) {
            System.out.println(ansi().fg(RED).a("Автомобиль с ID '" + carId + "' не найден.").reset());
            return;
        }
        if (!car.isAvailable()) {
            System.out.println(ansi().fg(RED).a("Автомобиль недоступен для продажи.").reset());
            return;
        }
        if (client.getBudget() < car.getPrice()) {
            System.out.println(ansi().fg(RED).a("Недостаточный бюджет клиента.").reset());
            System.out.println("Бюджет клиента: " + ansi().fg(CYAN).a(client.getBudget() + " BYN").reset());
            System.out.println("Цена автомобиля: " + ansi().fg(CYAN).a(car.getPrice() + " BYN").reset());
            return;
        }
        String orderId = "ORD-" + System.currentTimeMillis();
        Order order = new Order(orderId, client, car);
        car.setAvailable(false);
        System.out.println(ansi().fg(GREEN).bold().a("\n✓ Заказ успешно создан!").reset());
        System.out.println(ansi().fg(GREEN).a(order.toString()).reset());
    }

    private static int getIntInput() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine();
            return -1;
        }
    }
}