import java.util.Stack;

class StackDemo {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        st.push(6);
        st.push(7);
        st.push(8);
        st.push(9);
        st.push(10);
        System.out.println("Stack: " + st);
        st.pop();
        System.out.println("Popped element: " + st);
        System.out.println("Top element: " + st.peek());
    }
}