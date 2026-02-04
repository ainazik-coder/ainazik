import java.util.ArrayList;
public class pr18 {
    public static void main(String[] args) {
        ArrayList<String> movies = new ArrayList<>();
        movies.add("The Housemaid");
        movies.add("Avatar");
        movies.add("Beiysh");
        String first = "";
        String second = "";
        for (String m : movies) {
            if (m.length() > first.length()) {
                second = first;
                first = m;
            } else if (m.length() > second.length() && !m.equals(first)) {
                second = m;
            }
        }
        System.out.println(second);
    }
}