package LinkedListInplementation;

public class Main {
    public static void main(String[] args) {

        Stack stack = new Stack();

        stack.push(60);
        stack.push(70);
        stack.push(80);
        stack.push(90);
        stack.push(100);

        stack.print();

        System.out.println(stack.peek());

        stack.pop();
        stack.print();
    }
}
