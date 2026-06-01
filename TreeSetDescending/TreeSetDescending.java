import java.util.TreeSet;

class TreeSetDescending {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>();
        set.add(10);
        set.add(50);
        set.add(30);
        set.add(20);
        set.add(40);
        System.out.println("TreeSet in Ascending Order:");
        System.out.println(set);
        System.out.println("TreeSet in Descending Order:");
        System.out.println(set.descendingSet());
    }
}