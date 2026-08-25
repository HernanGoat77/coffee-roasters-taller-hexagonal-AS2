package coffeeroasters.infrastructure.adapter.inventory;

import coffeeroasters.domain.port.InventoryPort;
import java.util.HashMap;
import java.util.Map;

public class InMemoryInventoryAdapter implements InventoryPort {

    private final Map<String, Integer> stock = new HashMap<>();

    public void addStock(String beanName, int grams) {
        stock.put(beanName, grams);
    }

    @Override
    public boolean hasEnoughStock(String beanName, int grams) {

        Integer availableGrams = stock.get(beanName);

        if (availableGrams == null) {
            return false;
        }
        return availableGrams >= grams;

    }

}
