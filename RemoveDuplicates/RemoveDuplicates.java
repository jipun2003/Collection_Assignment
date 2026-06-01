import java.util.ArrayList;
import java.util.HashSet;

class RemoveDuplicates {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(20);
        list.add(40);
        list.add(10);
        list.add(50);
        System.out.println("Original ArrayList: " + list);
        HashSet<Integer> set = new HashSet<>(list);
        System.out.println("After Removing Duplicates: " + set);
    }
}