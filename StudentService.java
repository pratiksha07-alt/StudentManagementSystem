import java.util.ArrayList;
import java.util.List;
import java.io.*;

public class StudentService {

    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        if (findStudent(student.getId()) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        students.add(student);
        System.out.println("Student added successfully!");
    }

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            System.out.println("ID: " + student.getId());
            System.out.println("Name: " + student.getName());
            System.out.println("Age: " + student.getAge());
            System.out.println("Course: " + student.getCourse());
            System.out.println("----------------------");
        }
    }

    public Student findStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public void searchStudent(int id) {
        Student student = findStudent(id);

        if (student != null) {
            System.out.println("Student Found!");
            System.out.println("Name: " + student.getName());
            System.out.println("Age: " + student.getAge());
            System.out.println("Course: " + student.getCourse());
        } else {
            System.out.println("Student not found!");
        }
    }

    public void updateStudent(int id, String name, int age, String course) {
        Student student = findStudent(id);

        if (student != null) {
            student.setName(name);
            student.setAge(age);
            student.setCourse(course);
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    public void deleteStudent(int id) {
        Student student = findStudent(id);

        if (student != null) {
            students.remove(student);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    public void saveToFile() throws IOException {
        BufferedWriter writer = new BufferedWriter(
            new FileWriter("students.txt")
        );

        for (Student student : students) {
            writer.write(student.getId() + "\t"
                + student.getName() + "\t"
                + student.getAge() + "\t"
                + student.getCourse());

            writer.newLine();
        }

        writer.close();
        System.out.println("Student data saved successfully!");
    }

    public void loadFromFile() throws IOException {
        File file = new File("students.txt");

        if (!file.exists()) {
            System.out.println("No saved data found!");
            return;
        }

        students.clear();

        BufferedReader reader = new BufferedReader(
            new FileReader(file)
        );

        String line;

        while ((line = reader.readLine()) != null) {
            try {
                String[] data = line.split("\t", -1);

                if (data.length == 4) {
                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    int age = Integer.parseInt(data[2]);
                    String course = data[3];

                    students.add(new Student(id, name, age, course));
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid record skipped.");
            }
        }

        reader.close();
        System.out.println("Student data loaded successfully!");
    }
}