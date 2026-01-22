package todolist;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class TaskManagerTest {

    private TaskManager manager;
    private User user1;
    private User user2;

    @Before
    public void setUp() {
        manager = new TaskManager();
        user1 = new User("Saowaluck");
        user2 = new User("Naramon Sirakun");
    }

    @Test
    public void addUserTest() {
        manager.addUser(user1);
        assertEquals(user1, manager.findUser("Saowaluck"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void addUserTest_Null() {
        manager.addUser(null);
    }

    @Test
    public void findUserTest() {
        manager.addUser(user1);
        manager.addUser(user2);

        User found = manager.findUser("Naramon Sirakun");
        assertNotNull(found);
        assertEquals("Naramon Sirakun", found.getName()); 
    }

    @Test
    public void findUserTest_NotFound() {
        manager.addUser(user1);
        User found = manager.findUser("Nisarat Kawpok");
        assertNull(found);
    }
}