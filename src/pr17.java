import java.util.ArrayList;
public class pr17 {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Aisulu");
        students.add(null);
        students.add("Tilek");
        students.add(null);
        students.removeIf(name -> name == null);
        System.out.println(students);
    }
}
