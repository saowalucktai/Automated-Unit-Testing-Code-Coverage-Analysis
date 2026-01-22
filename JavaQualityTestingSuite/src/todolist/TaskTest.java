package todolist;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class TaskTest {
    private Task task;

    @Before
    public void setUp() {
        task = new Task("Do Homework");
    }

    @Test
    public void testCreateTask() {
        assertEquals("Do Homework", task.getTitle());
        assertFalse(task.isDone());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyTitle() { new Task(""); }

    @Test(expected = IllegalArgumentException.class)
    public void testNullTitle() { new Task(null); }

    @Test(expected = IllegalArgumentException.class)
    public void testWhitespaceTitle() { new Task("   "); }

    @Test
    public void testMarkDoneAndUndone() {
        assertFalse(task.isDone());
        task.markDone();
        assertTrue(task.isDone());
        task.markUndone();
        assertFalse(task.isDone());
    }

    @Test
    public void testMarkDoneTwice() {
        task.markDone();
        task.markDone();
        assertTrue(task.isDone());
    }

    @Test
    public void testMarkUndoneTwice() {
        task.markUndone();
        task.markUndone();
        assertFalse(task.isDone());
    }

    @Test
    public void testToggleStatusSeveralTimes() {
        for (int i = 0; i < 3; i++) {
            task.markDone();
            assertTrue(task.isDone());
            task.markUndone();
            assertFalse(task.isDone());
        }
    }

    @Test
    public void testGetterAfterStatusChange() {
        task.markDone();
        assertEquals("Do Homework", task.getTitle());
        assertTrue(task.isDone());
        task.markUndone();
        assertFalse(task.isDone());
    }

    @Test
    public void testMultipleTasks() {
        Task t1 = new Task("Read Book");
        Task t2 = new Task("Do Exercise");
        t1.markDone();
        assertTrue(t1.isDone());
        assertFalse(t2.isDone());
        assertEquals("Read Book", t1.getTitle());
    }
}
