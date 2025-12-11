import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class KthSmallest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Enter the number of elements
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        // Create an ArrayList to store numbers
        ArrayList<Integer> list = new ArrayList<>();

        // Input numbers into the ArrayList
        System.out.println("Enter the numbers:");
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        // Input the value of k
        System.out.print("Enter the value of k: ");
        int k = sc.nextInt();

        // Sort the ArrayList in ascending order
        Collections.sort(list);

        // k-th smallest element is at index (k-1)
        int kthSmallest = list.get(k - 1);

        // Display the result
        System.out.println("The " + k + "-th smallest element is: " + kthSmallest);
    }
}
