package service;

import model.Student;
import exception.StudentNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class StudentServiceImpl implements StudentOperations {

    private List<Student> students = new ArrayList<>();

    @Override
    public void addStudent(Student student) {
        for (Student s : students) {
            if (s.getId() == student.getId()) {
                throw new IllegalArgumentException("Student with this ID already exists");
            }
        }
        students.add(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return students;
    }

    @Override
    public Student getStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        throw new StudentNotFoundException("Student not found with ID: " + id);
    }

    @Override
    public void updateStudent(int id, Student updatedStudent) {
        Student existing = getStudentById(id);
        existing.setName(updatedStudent.getName());
        existing.setAge(updatedStudent.getAge());
        existing.setCourse(updatedStudent.getCourse());
        existing.setFee(updatedStudent.getFee());
    }

    @Override
    public void deleteStudent(int id) {
        Student s = getStudentById(id);
        students.remove(s);
    }

}
