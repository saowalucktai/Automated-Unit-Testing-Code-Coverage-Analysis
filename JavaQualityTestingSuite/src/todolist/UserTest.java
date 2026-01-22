package todolist;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;
import java.util.List;

public class UserTest {
    private User user;
    private Task task1;
    private Task task2;
    private Task task3;

    @Before
    public void setUp() {
        user = new User("Saowaluck");
        task1 = new Task("Do Homework");
        task2 = new Task("Read Exam Book");
        task3 = new Task("Go Running");
    }

    @Test
    public void CreateUserTest() {
        assertNotNull(user);
        assertEquals("Saowaluck", user.getName());
        assertTrue(user.getTasks().isEmpty());
    }

    @Test(expected = IllegalArgumentException.class)
    public void UserTest_EmptyName() {
        new User("");
    }

    @Test(expected = IllegalArgumentException.class)
    public void UserTest_NullName() {
        new User(null);
    }

    @Test
    public void addTaskTest() {
        user.addTask(task1);
        assertEquals(1, user.getTasks().size());
        assertEquals(task1, user.getTasks().get(0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void addTaskTest_Null() {
        user.addTask(null);
    }

    @Test
    public void removeTaskTest() {
        user.addTask(task1);
        user.addTask(task2);
        assertEquals(2, user.getTasks().size());

        user.removeTask("Read Exam Book");

        assertEquals(1, user.getTasks().size());
        assertEquals("Do Homework", user.getTasks().get(0).getTitle());
    }

    @Test
    public void removeTaskTest_NotFound() {
        user.addTask(task1);
        user.removeTask("Cooking");
        assertEquals(1, user.getTasks().size());
    }

    @Test
    public void removeTaskTest_CaseInsensitive() {
        user.addTask(task1);
        user.addTask(task2);
        user.removeTask("read exam book"); 
        assertEquals(1, user.getTasks().size());
        assertEquals("Do Homework", user.getTasks().get(0).getTitle());
    }

    @Test
    public void removeTask_MultipleTasks() {
        user.addTask(task1);
        user.addTask(task2);
        user.addTask(task3);

        assertEquals(3, user.getTasks().size());
        user.removeTask("Do Homework");
        user.removeTask("Go Running");

        List<Task> tasks = user.getTasks();
        assertEquals(1, tasks.size());
        assertEquals("Read Exam Book", tasks.get(0).getTitle());
    }

    @Test
    public void getTasks_ReturnsMutableList() {
        user.addTask(task1);
        List<Task> taskList = user.getTasks();
        taskList.add(task2); 
        assertEquals(2, user.getTasks().size()); 
    }
}
