package coffeeroasters.domain.port;

import coffeeroasters.domain.Order;

public interface OrderRepositoryPort {

    void save(Order order);

}
