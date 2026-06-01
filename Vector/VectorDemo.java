import java.util.Vector;
public class VectorDemo {
    public static void main(String[] args) {
        Vector<String> v = new Vector<>();
        v.add("Java");
        v.add("Python");
        v.add("C++");
        v.add("JavaScript");
        v.add("python");
        v.add("Java");
        for(String n : v){
            System.out.println("Vector: " + n);
        }
    }
}