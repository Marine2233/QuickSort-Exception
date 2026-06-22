package sortExceptions.Quicksort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class Quick {
    public static void main(String[] args) {
        Integer[]ints = {79,156,92,1,-10,101,-82};
        Quick.sort(ints,0,ints.length-1);
       // Arrays.stream(ints).forEach(System.out::println);
//        ArrayList<Product> products = new ArrayList<>(Arrays.asList(
//                new Product(2200,"p1"),
//                new Product(1800,"p2"),
//                new Product(4200,"p7")));

//
//        Quick.sort(products,0,products.size()-1,Comparator.comparing(Product::getCost));
//        products.forEach(System.out::println);

        Product[]products = {new Product(2200,"p1"),
        new Product(5800,"p3"),
        new Product(1000,"p5")};

        Quick.sort(products,0,products.length-1);
        //Arrays.stream(products).forEach(System.out::println);

        Player[]players ={new Player("pl101",27000),
        new Player("p98",1800),
        new Player("p1",198)};

        Quick.sort(players,0,players.length-1);
        Arrays.stream(players).forEach(System.out::println);

    }

    public static  <T> void sort(ArrayList<T>list,int lIdx,int rIdx, Comparator<T>comparator){
        if (lIdx > rIdx)return;

        int pivot = partition(list,lIdx,rIdx,comparator);
        sort(list,lIdx,pivot-1,comparator);
        sort(list,pivot+1,rIdx,comparator);
    }

    private static  <T> int partition(ArrayList<T> list, int lIdx, int rIdx, Comparator<T> comparator) {
        T pivot = list.get(rIdx);
        int min = lIdx -1;

        for (int i = lIdx; i < rIdx; i++){
            if (comparator.compare(list.get(i),pivot) < 0){
                min++;
                swap(list,min,i);
            }
        }
        swap(list,min+1,rIdx);
        return min+1;
    }

    private static <T> void swap(ArrayList<T> list, int i, int min) {
        T temp = list.get(i);
        list.set(i, list.get(min));
        list.set(min,temp);
    }

    public static <T extends Comparable<T>> void sort(T[]array,int l,int r){
        if (l > r)return;

        int pivot = partition(array,l,r);
        sort(array,l,pivot-1);
        sort(array,pivot+1,r);

    }

    private static <T extends Comparable<T>> int partition(T[] array, int l, int r) {
        T pivot = array[r];
        //эл-т предыдущий или точка начала при первой сортировки
        int min = l-1;
        for (int i = l; i < r;i++){
            T current = array[i];
            if (current.compareTo(pivot) < 0){
                min++;
                //меняем минимум с текущим
                swap(array,min,i);
            }
        }
        //меняем сл-й с правым
        swap(array,min+1,r);
        //отдаем опорный
        return min+1;
    }

    private static <T>void swap(T[] array, int min, int i) {
        T temp = array[min];
        array[min] = array[i];
        array[i] = temp;
    }
}
