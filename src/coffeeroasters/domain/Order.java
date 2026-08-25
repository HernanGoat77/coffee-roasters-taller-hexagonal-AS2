package coffeeroasters.domain;

public class Order {
    private final CoffeeBean coffeeBean;
    private final int gramsRequested;
    private final String brewMethod;

    public Order(CoffeeBean coffeeBean, int gramsRequested, String brewMethod) {

        this.coffeeBean = coffeeBean;
        this.gramsRequested = gramsRequested;
        this.brewMethod = brewMethod;

    }

    public CoffeeBean getCoffeeBean() {
        return coffeeBean;
    }

    public int getGramsRequested() {
        return gramsRequested;
    }

    public String getBrewMethod() {
        return brewMethod;
    }

}
