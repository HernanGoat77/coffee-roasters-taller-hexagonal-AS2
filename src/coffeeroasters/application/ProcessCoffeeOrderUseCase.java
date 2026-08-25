package coffeeroasters.application;

import coffeeroasters.domain.CoffeeBean;
import coffeeroasters.domain.Order;
import coffeeroasters.domain.exception.InsufficientInventoryException;
import coffeeroasters.domain.port.InventoryPort;
import coffeeroasters.domain.port.OrderRepositoryPort;

public class ProcessCoffeeOrderUseCase {

    private final InventoryPort inventoryPort;
    private final OrderRepositoryPort orderRepositoryPort;

    public ProcessCoffeeOrderUseCase(InventoryPort inventoryPort, OrderRepositoryPort orderRepositoryPort) {

        this.inventoryPort = inventoryPort;
        this.orderRepositoryPort = orderRepositoryPort;
    }

    public Order execute(String beanName, int gramsRequested, String brewMethod) {

        if (!inventoryPort.hasEnoughStock(beanName, gramsRequested)) {

            throw new InsufficientInventoryException("No hay suficiente stock");

        } else {

            CoffeeBean coffeeBean = new CoffeeBean(beanName);
            Order order = new Order(coffeeBean, gramsRequested, brewMethod);

            orderRepositoryPort.save(order);

            return order;

        }

    }

}
