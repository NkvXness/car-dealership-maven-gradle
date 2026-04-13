package com.dealership.services;

import com.dealership.models.Client;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Сервис для работы с клиентами
 */
public class ClientService {
    private List<Client> clients;

    public ClientService() {
        this.clients = new ArrayList<>();
        initializeClients();
    }

    /**
     * Инициализация тестовых данных
     */
    private void initializeClients() {
        clients.add(new Client("1", "Иванов Иван Иванович", "+375-29-123-45-67", "ivanov@mail.ru", 300000));
        clients.add(new Client("2", "Петрова Мария Сергеевна", "+375-44-234-56-78", "petrova@mail.ru", 500000));
        clients.add(new Client("3", "Сидоров Алексей Петрович", "=375-44-345-67-89", "sidorov@mail.ru", 200000));
        clients.add(new Client("4", "Смирнова Ольга Николаевна", "+375-29-456-78-90", "smirnova@mail.ru", 450000));
        clients.add(new Client("5", "Козлов Дмитрий Александрович", "+375-29-567-89-01", "kozlov@mail.ru", 150000));
    }

    /**
     * Фильтрация клиентов по бюджету (минимальная сумма)
     * @param minBudget минимальный бюджет
     * @return список клиентов с бюджетом >= minBudget
     */
    public List<Client> filterClientsByBudget(double minBudget) {
        return clients.stream()
                .filter(client -> client.getBudget() >= minBudget)
                .collect(Collectors.toList());
    }

    /**
     * Фильтрация клиентов по диапазону бюджета
     * @param minBudget минимальный бюджет
     * @param maxBudget максимальный бюджет
     * @return список клиентов с бюджетом в заданном диапазоне
     */
    public List<Client> filterClientsByBudgetRange(double minBudget, double maxBudget) {
        return clients.stream()
                .filter(client -> client.getBudget() >= minBudget && client.getBudget() <= maxBudget)
                .collect(Collectors.toList());
    }

    /**
     * Получить всех клиентов
     * @return список всех клиентов
     */
    public List<Client> getAllClients() {
        return new ArrayList<>(clients);
    }

    /**
     * Добавить клиента
     * @param client клиент для добавления
     */
    public void addClient(Client client) {
        clients.add(client);
    }

    /**
     * Получить клиента по ID
     * @param id идентификатор клиента
     * @return клиент или null
     */
    public Client getClientById(String id) {
        return clients.stream()
                .filter(client -> client.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}