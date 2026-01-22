package student;

import static org.junit.Assert.*;

import org.junit.Test;
import java.util.List;
import org.junit.Before;
import java.util.Arrays;

public class StudentRepositoryTest {
	private StudentRepository StuRepo;
    private Student stu1;
    private Student stu2;
	
    @Before
    public void setUp() throws Exception {
        StuRepo = new StudentRepository();
        stu1 = new Student("6630200667", "Saowaluck", 3.50);
        stu2 = new Student("6630202295", "Tanapat", 3.00);
        
        StuRepo.add(stu1);
        StuRepo.add(stu2);
    }
    
    @Test
    public void addStudentTest() {
        List<Student> actual = StuRepo.getAll();
        List<Student> expected = Arrays.asList(stu1, stu2);
        assertTrue("Students were not added correctly", actual.equals(expected));
    }
    
    @Test
    public void findByIdPositiveTest() {
        String targetId = "6630200667";
        Student res = StuRepo.findById(targetId);

        assertNotNull("Student should be found by ID", res);
        assertEquals("Returned student is not correct", stu1, res);
    }
    
    @Test
    public void findByIdNegativeTest() {
        String targetId = "6630200104";
        Student res = StuRepo.findById(targetId);

        assertNull("Student should not be found by wrong ID", res);
    }
}
