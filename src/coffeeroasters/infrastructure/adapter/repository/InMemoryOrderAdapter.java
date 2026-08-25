package coffeeroasters.infrastructure.adapter.repository;

import coffeeroasters.domain.Order;
import coffeeroasters.domain.port.OrderRepositoryPort;
import java.util.ArrayList;
import java.util.List;

public class InMemoryOrderAdapter implements OrderRepositoryPort {

    private final List<Order> orders = new ArrayList<>();

    @Override
    public void save(Order order) {

        orders.add(order);

    }

}
