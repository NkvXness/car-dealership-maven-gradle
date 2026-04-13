package com.dealership;

import com.dealership.models.Client;
import com.dealership.services.ClientService;
import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import java.util.List;

public class ClientServiceTest {
    private ClientService clientService;

    @Before
    public void setUp() {
        clientService = new ClientService();
    }

    @Test
    public void testGetAllClientsNotEmpty() {
        List<Client> clients = clientService.getAllClients();
        assertFalse(clients.isEmpty());
    }

    @Test
    public void testFilterClientsByBudget() {
        List<Client> clients = clientService.filterClientsByBudget(400000);
        assertFalse(clients.isEmpty());
        for (Client c : clients) {
            assertTrue(c.getBudget() >= 400000);
        }
    }

    @Test
    public void testFilterClientsByBudgetNoResults() {
        List<Client> clients = clientService.filterClientsByBudget(9999999);
        assertTrue(clients.isEmpty());
    }

    @Test
    public void testGetClientById() {
        Client client = clientService.getClientById("1");
        assertNotNull(client);
        assertEquals("Иванов Иван Иванович", client.getName());
    }

    @Test
    public void testGetClientByIdNotFound() {
        Client client = clientService.getClientById("999");
        assertNull(client);
    }
}