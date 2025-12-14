import java.util.Scanner;

public class StudentArray {
    public static void main(String[] args) {
        
        String[] students = {"Saroj", "Sushant", "Ujjwal", "Rabina", "Sandesh"};

        System.out.println("All Students:");
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

        System.out.println("Name at index 2: " + students[2]);

        students[4] = "Sandesh";
        System.out.println("Updated name at index 4: " + students[4]);

        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a new name to update index 1: ");
        String newName = scan.nextLine();

        students[1] = newName; 

        System.out.println("\nUpdated Array:");
        for (String s : students) {
            System.out.println(s);
        }

        scan.close();
    }
}
