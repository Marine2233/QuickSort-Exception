package sortExceptions.Quicksort;

public class Product implements Comparable<Product> {
    private String name;
    private double cost;

    public Product(double cost, String name) {
        this.cost = cost;
        this.name = name;
    }

    @Override
    public String toString() {
        return name + '\'' + cost;
    }

    public double getCost() {
        return cost;
    }

    public String getName() {
        return name;
    }

    @Override
    public int compareTo(Product o) {
        return Double.compare(this.cost,o.getCost());
    }
}
