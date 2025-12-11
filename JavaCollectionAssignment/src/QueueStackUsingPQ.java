import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.Scanner;

public class QueueStackUsingPQ {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input the number of elements
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        // Create a PriorityQueue for Queue (FIFO) with custom comparator
        PriorityQueue<Integer> queue = new PriorityQueue<>(new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return a - b; // Natural order: smallest element first
            }
        });

        // Input elements for the queue
        System.out.println("Enter elements for Queue:");
        for (int i = 0; i < n; i++) {
            queue.add(sc.nextInt());
        }

        // Display Queue elements in FIFO order
        System.out.println("Queue elements (FIFO order):");
        while (!queue.isEmpty()) {
            System.out.print(queue.poll() + " "); // poll() removes and returns the head
        }
        System.out.println();

        // Create a PriorityQueue for Stack (LIFO) with custom comparator
        PriorityQueue<Integer> stack = new PriorityQueue<>(new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return b - a; // Reverse order: largest element first simulates LIFO
            }
        });

        // Input elements for the stack
        System.out.println("Enter elements for Stack:");
        for (int i = 0; i < n; i++) {
            stack.add(sc.nextInt());
        }

        // Display Stack elements in LIFO order
        System.out.println("Stack elements (LIFO order):");
        while (!stack.isEmpty()) {
            System.out.print(stack.poll() + " "); // poll() removes the head (largest first)
        }
        System.out.println();
    }
}
