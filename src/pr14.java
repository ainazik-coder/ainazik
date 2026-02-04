import java.util.ArrayList;
public class pr14 {
    public static void main(String[] args) {
        ArrayList<String> words = new ArrayList<>();
        words.add("kiwi");
        words.add("orange");
        words.add("banana");
        for (int i = 0; i < words.size(); i++) {
            String w = words.get(i);
            w = w.replaceAll("[aeiouAEIOU]", "*");
            words.set(i, w);
        }
        System.out.println(words);
    }
}