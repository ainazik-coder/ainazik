import java.util.ArrayList;
public class pr4 {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Kiwi");
        fruits.add("Banana");
        fruits.add("Grape");
        fruits.add("Lemon");
        fruits.add("Banana");
        fruits.removeIf(fruit -> fruit.equals("Banana"));
        System.out.println(fruits);
    }
}
