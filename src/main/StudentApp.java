package main;
import service.StudentServiceImpl;
import service.StudentOperations;
import model.Student;

import java.util.List;
import java.util.Scanner;

public class StudentApp {

    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);
        StudentOperations service=new StudentServiceImpl();

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = Integer.parseInt(sc.nextLine());
            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        System.out.print("Enter Fee: ");
                        double fee = Double.parseDouble(sc.nextLine());

                        Student s = new Student(id, name, age, course, fee);
                        service.addStudent(s);

                        System.out.println("✅ Student added successfully");
                        break;
                    case 2:
                        List<Student> students = service.getAllStudents();
                        if (students.isEmpty()) {
                            System.out.println("No students found.");
                        } else {
                            for (Student st : students) {
                                System.out.println(st);
                            }
                        }
                        break;
                    case 3:
                        System.out.print("Enter ID: ");
                        int searchId = Integer.parseInt(sc.nextLine());
                        System.out.println(service.getStudentById(searchId));
                        break;
                    case 4:
                        System.out.print("Enter ID to update: ");
                        int updateId = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Age: ");
                        int newAge = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Course: ");
                        String newCourse = sc.nextLine();

                        System.out.print("Enter New Fee: ");
                        double newFee = Double.parseDouble(sc.nextLine());

                        Student updated =
                                new Student(updateId, newName, newAge, newCourse, newFee);

                        service.updateStudent(updateId, updated);
                        System.out.println("✅ Student updated");
                        break;
                    case 5:
                        System.out.print("Enter ID to delete: ");
                        int deleteId = Integer.parseInt(sc.nextLine());
                        service.deleteStudent(deleteId);
                        System.out.println("✅ Student deleted");
                        break;
                    case 6:
                        System.out.println("Goodbye!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
        }
    }
}

