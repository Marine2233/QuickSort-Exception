package sortExceptions.exception;

public class Product {
    private String name;
    private double cost;

    public Product(double cost, String name) throws IllegalArgumentException{
        if (cost <= 0)throw new IllegalArgumentException("Цена не может быть отрицательной.");
        this.cost = cost;
        this.name = name;
    }

    public double getCost() {
        return cost;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + '\'' + cost;
    }
}
