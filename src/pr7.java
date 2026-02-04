import java.util.ArrayList;
public class pr7 {
    public static void main(String[] args) {
        ArrayList<String> flowers = new ArrayList<>();
        flowers.add("Peony");
        flowers.add("Rose");
        flowers.add("Mayweed");
        flowers.add("Lily");
        flowers.add("Rose");
        flowers.add("Tulip");
        flowers.add("Rose");
        int first = flowers.indexOf("Rose");
        int last = flowers.lastIndexOf("Rose");
        System.out.println(first);
        System.out.println(last);
    }
}
