import java.util.ArrayList;
public class pr5 {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>();
        colors.add("Pink");
        colors.add("Blue");
        colors.add("Brown");
        colors.add("Green");
        for (int i = 0; i < colors.size(); i++) {
            colors.set(i, "Black");
        }
        System.out.println(colors);
    }
}
