import java.util.ArrayDeque;
import java.util.Queue;

public final class StackUsingQueues {
    private Queue<Integer> active = new ArrayDeque<>();
    private Queue<Integer> spare = new ArrayDeque<>();

    public void push(int value) {
        spare.add(value);
        while (!active.isEmpty()) {
            spare.add(active.remove());
        }
        Queue<Integer> empty = active;
        active = spare;
        spare = empty;
    }

    public int pop() {
        return active.remove();
    }

    public int top() {
        return active.element();
    }

    public boolean isEmpty() {
        return active.isEmpty();
    }

    public static void main(String[] args) {
        StackUsingQueues stack = new StackUsingQueues();
        stack.push(10);
        stack.push(20);
        System.out.println(stack.top());
        System.out.println(stack.pop());
        stack.push(30);
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.isEmpty());
    }
}
