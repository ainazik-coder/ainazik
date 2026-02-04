import java.util.ArrayList;
public class pr10 {
    public static void main(String[] args) {
        int[] numbers = {3, 10, 5, 8};
        ArrayList<Integer> list = new ArrayList<>();
        for (int num : numbers) {
            list.add(num);
        }
        System.out.println(list);
    }
}