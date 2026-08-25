package coffeeroasters.domain.port;

public interface InventoryPort {

    boolean hasEnoughStock(String beanName, int grams);

}
