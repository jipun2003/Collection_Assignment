import java.util.LinkedHashSet;

class LinkedHashSetDemo {
    public static void main(String[] args) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);
        set.add(50);
        System.out.println("Elements in LinkedHashSet:");
        for (Integer num : set) {
            System.out.println(num);
        }
    }
}