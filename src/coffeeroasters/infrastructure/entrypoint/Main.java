package coffeeroasters.infrastructure.entrypoint;

import coffeeroasters.application.ProcessCoffeeOrderUseCase;
import coffeeroasters.domain.Order;
import coffeeroasters.domain.exception.InsufficientInventoryException;
import coffeeroasters.infrastructure.adapter.inventory.InMemoryInventoryAdapter;
import coffeeroasters.infrastructure.adapter.repository.InMemoryOrderAdapter;

public class Main {

    public static void main(String[] args) {

        InMemoryInventoryAdapter inMemoryInventoryAdapter = new InMemoryInventoryAdapter();

        inMemoryInventoryAdapter.addStock("Geisha", 500);

        InMemoryOrderAdapter inMemoryOrderAdapter = new InMemoryOrderAdapter();

        ProcessCoffeeOrderUseCase processCoffeeOrderUseCase = new ProcessCoffeeOrderUseCase(inMemoryInventoryAdapter,
                inMemoryOrderAdapter);

        try {

            Order order = processCoffeeOrderUseCase.execute("Geisha", 200, "Metodo 1"); // Prueba Buena
            System.out.println("Pedido confirmado : " + order.getBrewMethod());

        } catch (InsufficientInventoryException e) {
            System.out.println("Rechazado " + e.getMessage());
        }

        try {
            Order order2 = processCoffeeOrderUseCase.execute("Geisha", 999, "Metodo 2"); // Prueba Mala
            System.out.println("Pedido confirmado : " + order2.getBrewMethod());

        } catch (InsufficientInventoryException E) {
            System.out.println("Rechazado " + E.getMessage());
        }

    }

}
