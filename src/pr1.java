import java.util.ArrayList;
public class pr1 {
    public static void main(String[] args) {
        ArrayList<String> books1 = new ArrayList<>();
        books1.add("The Alchemist");
        books1.add("Tangled");
        books1.add("The Master and Margarita");
        ArrayList<String> books2 = new ArrayList<>();
        books2.add("Tangled");
        books2.add("War and Peace");
        books2.add("Pride and Prejudice");
        ArrayList<String> result = new ArrayList<>();
        for (String book : books1) {
            if (!result.contains(book)) {
                result.add(book);
            }
        }
        for (String book : books2) {
            if (!result.contains(book)) {
                result.add(book);
            }
        }
        System.out.println(result);
    }
}
