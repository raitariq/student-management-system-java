package service;
import model.Student;
import java.util.List;

public interface StudentOperations {
    void addStudent(Student student);
    List<Student> getAllStudents();
    Student getStudentById(int id);
    void updateStudent(int id, Student student);
    void deleteStudent(int id);

}
