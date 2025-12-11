import java.util.LinkedList;
import java.util.Scanner;

public class LinkedListEquality {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create two LinkedLists
        LinkedList<Integer> list1 = new LinkedList<>();
        LinkedList<Integer> list2 = new LinkedList<>();

        System.out.print("Enter size of first LinkedList: ");
        int n1 = sc.nextInt();
        System.out.println("Enter elements of first LinkedList:");
        for (int i = 0; i < n1; i++) {
            list1.add(sc.nextInt());
        }

        System.out.print("\nEnter size of second LinkedList: ");
        int n2 = sc.nextInt();
        System.out.println("Enter elements of second LinkedList:");
        for (int i = 0; i < n2; i++) {
            list2.add(sc.nextInt());
        }

        // Compare lists using equals() method
        if (list1.equals(list2)) {
            System.out.println("\nBoth LinkedLists are EQUAL.");
        } else {
            System.out.println("\nLinkedLists are NOT equal.");
        }
    }
}
