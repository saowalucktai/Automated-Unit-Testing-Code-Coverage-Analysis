package student;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;

public class StudentTest {
	private Student stu;

    @Before
    public void setUp() throws Exception {
        String id = "6630200667";
        String name = "Saowaluck";
        double gpa = 3.33;
        stu = new Student(id, name, gpa);   
    }
	
	@Test
	public void getIdTest() {
		assertEquals("6630200667", stu.getId());
	}
	
	@Test 
	public void getNameTest() {
		assertEquals("Saowaluck", stu.getName());
	}
	
	@Test
	public void getGpaTest() {
		assertEquals(3.33,stu.getGpa(), 0.001);
	}
	
	@Test
	public void setGpaTest() {
		double NewGpa = 3.90;
		stu.setGpa(NewGpa);
		assertEquals(NewGpa, stu.getGpa(), 0);
	}
}
