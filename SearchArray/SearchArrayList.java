import java.util.ArrayList;

public class SearchArrayList {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");
        list.add("HTML");
        String element = "Java";
        if (list.contains(element)) {
            System.out.println(element + " is present in the ArrayList.");
        } else {
            System.out.println(element + " is not present in the ArrayList.");
        }
    }
}