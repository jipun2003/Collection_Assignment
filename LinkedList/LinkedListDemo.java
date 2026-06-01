import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");
        System.out.println("Original List: " + list);
        list.add(1, "HTML");
        list.add(3, "JavaScript");
        System.out.println("Updated List: " + list);
    }
}
