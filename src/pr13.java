import java.util.ArrayList;
public class pr13 {
    public static void main(String[] args) {
        ArrayList<String> songs = new ArrayList<>();
        songs.add("Hello");
        songs.add("Window");
        songs.add("Butterfly");
        String shortest = songs.get(0);
        for (String song : songs) {
            if (song.length() < shortest.length()) {
                shortest = song;
            }
        }
        System.out.println(shortest);
    }
}