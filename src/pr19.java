import java.util.ArrayList;
public class pr19 {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Orange");
        fruits.add("Banana");
        fruits.add("Kiwi");
        ArrayList<Integer> lengths = new ArrayList<>();
        for (String fruit : fruits) {
            lengths.add(fruit.length());
        }
        System.out.println(lengths);
    }
}