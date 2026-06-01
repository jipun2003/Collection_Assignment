import java.util.PriorityQueue;

class PriorityQueueDemo {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(50);
        pq.add(20);
        pq.add(40);
        pq.add(10);
        pq.add(30);
        System.out.println("PriorityQueue: " + pq);
        System.out.println("Removed Element: " + pq.poll());
        System.out.println("PriorityQueue after removal: " + pq);
    }
}