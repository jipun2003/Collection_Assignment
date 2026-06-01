import java.util.PriorityQueue;

class PriorityQueueNaturalSort {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(50);
        pq.add(10);
        pq.add(40);
        pq.add(20);
        pq.add(30);
        System.out.println("Elements in Natural Sorted Order:");
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
    }
}