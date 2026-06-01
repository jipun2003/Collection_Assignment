import java.util.HashSet;
import java.util.LinkedHashSet;

class SetComparison {
    public static void main(String[] args) {
        HashSet<Integer> hashSet = new HashSet<>();
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<>();
        int[] nums = {50, 20, 40, 10, 30};
        for (int num : nums) {
            hashSet.add(num);
            linkedHashSet.add(num);
        }
        System.out.println("HashSet Output:");
        System.out.println(hashSet);
        System.out.println("\nLinkedHashSet Output:");
        System.out.println(linkedHashSet);
    }
}