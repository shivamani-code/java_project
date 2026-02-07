import java.util.ArrayList;
import java.util.Scanner;
 
public class StudentRecords {

    static Scanner sc = new Scanner(System.in);

    // Parallel ArrayLists (index = same student)
    static ArrayList<Integer> ids = new ArrayList<>();
    static ArrayList<String> names = new ArrayList<>();
    static ArrayList<Integer> ages = new ArrayList<>();
    static ArrayList<String> courses = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== STUDENT RECORD SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: searchStudent(); break;
                case 4: updateStudent(); break;
                case 5: deleteStudent(); break;
                case 6:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ADD
    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        if (ids.contains(id)) {
            System.out.println("ID already exists!");
            return;
        }

        sc.nextLine(); // clear buffer

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        ids.add(id);
        names.add(name);
        ages.add(age);
        courses.add(course);

        System.out.println("Student added successfully!");
    }

    // VIEW
    static void viewStudents() {
        if (ids.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\nID | Name | Age | Course");
        System.out.println("-------------------------");

        for (int i = 0; i < ids.size(); i++) {
            System.out.println(
                ids.get(i) + " | " +
                names.get(i) + " | " +
                ages.get(i) + " | " +
                courses.get(i)
            );
        }
    }

    // SEARCH
    static void searchStudent() {
        System.out.print("Enter ID to search: ");
        int id = sc.nextInt();

        for (int i = 0; i < ids.size(); i++) {
            if (ids.get(i) == id) {
                System.out.println("Found:");
                System.out.println("Name: " + names.get(i));
                System.out.println("Age: " + ages.get(i));
                System.out.println("Course: " + courses.get(i));
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // UPDATE
    static void updateStudent() {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();

        for (int i = 0; i < ids.size(); i++) {
            if (ids.get(i) == id) {
                sc.nextLine();

                System.out.print("New Name: ");
                names.set(i, sc.nextLine());

                System.out.print("New Age: ");
                ages.set(i, sc.nextInt());
                sc.nextLine();

                System.out.print("New Course: ");
                courses.set(i, sc.nextLine());

                System.out.println("Student updated!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // DELETE
    static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        for (int i = 0; i < ids.size(); i++) {
            if (ids.get(i) == id) {
                ids.remove(i);
                names.remove(i);
                ages.remove(i);
                courses.remove(i);

                System.out.println("Student deleted!");
                return;
            }
        }

        System.out.println("Student not found!");
    }
}
