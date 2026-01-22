package student;

import java.util.List;

public class StudentService {
    private StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public void registerStudent(String id, String name, double gpa) {
        Student student = new Student(id, name, gpa);
        repository.add(student);
    }

    public double calculateAverageGpa() {
        List<Student> students = repository.getAll();
        if (students.isEmpty()) return 0.0;

        double sum = 0;
        for (Student s : students) {
            sum += s.getGpa();
        }
        return sum / students.size();
    }

    public boolean isExcellent(String id) {
        Student student = repository.findById(id);
        return student != null && student.getGpa() >= 3.5;
    }
}