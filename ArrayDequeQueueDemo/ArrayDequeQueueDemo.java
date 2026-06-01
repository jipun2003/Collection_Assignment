import java.util.ArrayDeque;

class ArrayDequeQueueDemo {
    public static void main(String[] args) {
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);
        queue.offer(50);
        System.out.println("Queue: " + queue);
        System.out.println("Front Element: " + queue.peek());
        System.out.println("Removed Element: " + queue.poll());
        System.out.println("Queue After Removal: " + queue);
    }
}