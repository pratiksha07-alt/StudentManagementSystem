import java.util.Scanner;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Save Student Data");
            System.out.println("7. Load Student Data");
            System.out.println("8. Exit");

            int choice = readNumber(sc, "Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        int id = readNumber(sc, "Enter Student ID: ");
                        String name = readText(sc, "Enter Name: ");
                        int age = readNumber(sc, "Enter Age: ");
                        String course = readText(sc, "Enter Course: ");

                        if (id <= 0 || age <= 0) {
                            System.out.println("ID and age must be positive!");
                            break;
                        }

                        service.addStudent(
                            new Student(id, name, age, course)
                        );
                        break;

                    case 2:
                        service.displayStudents();
                        break;

                    case 3:
                        int searchId = readNumber(sc, "Enter Student ID: ");
                        service.searchStudent(searchId);
                        break;

                    case 4:
                        int updateId = readNumber(sc, "Enter Student ID: ");
                        String newName = readText(sc, "Enter New Name: ");
                        int newAge = readNumber(sc, "Enter New Age: ");
                        String newCourse = readText(sc, "Enter New Course: ");

                        if (newAge <= 0) {
                            System.out.println("Age must be positive!");
                            break;
                        }

                        service.updateStudent(
                            updateId, newName, newAge, newCourse
                        );
                        break;

                    case 5:
                        int deleteId = readNumber(sc, "Enter Student ID: ");
                        service.deleteStudent(deleteId);
                        break;

                    case 6:
                        service.saveToFile();
                        break;

                    case 7:
                        service.loadFromFile();
                        break;

                    case 8:
                        System.out.println("Thank you!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            }
        }
    }

    public static int readNumber(Scanner sc, String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    public static String readText(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("This field cannot be empty!");
        }
    }
}