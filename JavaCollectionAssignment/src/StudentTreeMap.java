import java.util.Scanner;
import java.util.TreeMap;

class Student {
    String name;
    int age;
    String department;

    // Constructor
    Student(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }

    // Display format
    public String toString() {
        return "Name: " + name + ", Age: " + age + ", Department: " + department;
    }
}

public class StudentTreeMap {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // TreeMap with String ID
        TreeMap<String, Student> studentMap = new TreeMap<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // clear buffer

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student ID : ");
            String id = sc.nextLine();

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter student age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter student department: ");
            String dept = sc.nextLine();

            // Add to TreeMap
            studentMap.put(id, new Student(name, age, dept));
        }

        // Display all students
        System.out.println("\nStudent Details:");
        for (String id : studentMap.keySet()) {
            System.out.println("ID: " + id + " -> " + studentMap.get(id));
        }
    }
}
