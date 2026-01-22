package student;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import java.util.List;

public class StudentServiceTest {
    private StudentRepository StuRepo;
    private StudentService StuServic;

    @Before
    public void setUp() throws Exception {
        StuRepo = new StudentRepository();
        StuServic = new StudentService(StuRepo);

        StuServic.registerStudent("6630200667", "Saowaluck", 3.5);
        StuServic.registerStudent("6630202295", "Tanapat", 3.00);
    }

    @Test
    public void registerStudentTest() {
        List<Student> students = StuRepo.getAll();
        assertEquals("Repository should contain exactly two students.", 2, students.size());

        Student firstStudent = students.get(0);
        assertEquals("6630200667", firstStudent.getId());
        assertEquals("Saowaluck", firstStudent.getName());
        assertEquals(3.5, firstStudent.getGpa(), 0.001); 
    }

    @Test
    public void calculateAverageGpaTest() {
        double average = StuServic.calculateAverageGpa();
        double expected = (3.5 + 3.00) / 2; 
        assertEquals(expected, average, 0.001);
    }

    @Test
    public void calculateAverageGpaTest_emptyList() {
        StuRepo = new StudentRepository(); 
        StuServic = new StudentService(StuRepo);

        double average = StuServic.calculateAverageGpa();
        assertEquals(0.0, average, 0.001);
    }

    @Test
    public void isExcellentTest() {
        assertTrue("Student with GPA 3.5 should be excellent.", StuServic.isExcellent("6630200667"));
        assertFalse("Student with GPA 3.00 should NOT be excellent.", StuServic.isExcellent("6630202295"));
    }

    @Test
    public void isExcellentEmptyOrInvalidIdTest() {
        assertFalse("Should return false for a non-existent student ID.", StuServic.isExcellent("non-existent-id"));
    }  
}
