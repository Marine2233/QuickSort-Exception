package sortExceptions.Quicksort;

public class Player implements Comparable<Player>{
    private String name;
    private int point;

    public Player(String name, int point) {
        this.name = name;
        this.point = point;
    }

    @Override
    public String toString() {
        return  name + '\'' + point;
    }

    public String getName() {
        return name;
    }

    public int getPoint() {
        return point;
    }

    @Override
    public int compareTo(Player o) {
        return Integer.compare(this.point,o.point);
    }
}
