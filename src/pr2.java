import java.util.ArrayList;
public class pr2 {
    public static void main(String[] args) {
        ArrayList<String> movies = new ArrayList<>();
        movies.add("The Housemaid");
        movies.add("Tangled");
        movies.add("House of the dragon");
        String longest = movies.get(0);
        for (String movie : movies) {
            if (movie.length() > longest.length()) {
                longest = movie;
            }
        }
        System.out.println(longest);
    }
}