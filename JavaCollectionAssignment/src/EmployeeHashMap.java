import java.util.HashMap;
import java.util.Scanner;

public class EmployeeHashMap {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // HashMap to store Employee ID and Department
        HashMap<String, String> employeeMap = new HashMap<>();

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine(); // clear buffer

        for (int i = 0; i < n; i++) {

            System.out.print("Enter Employee ID: ");
            String empId = sc.nextLine();

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            // Add to HashMap
            employeeMap.put(empId, dept);
        }

        // Display all employee mappings
        System.out.println("\nEmployee Details:");
        for (String id : employeeMap.keySet()) {
            System.out.println("Employee ID: " + id + " -> Department: " + employeeMap.get(id));
        }
    }
}
