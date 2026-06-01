import java.util.Stack;
import java.util.ArrayDeque;

class StackVsArrayDeque {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Stack:");
        System.out.println("Top Element: " + stack.peek());
        System.out.println("Popped Element: " + stack.pop());
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        deque.push(10);
        deque.push(20);
        deque.push(30);
        System.out.println("\nArrayDeque as Stack:");
        System.out.println("Top Element: " + deque.peek());
        System.out.println("Popped Element: " + deque.pop());
    }
}