package todolist;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import java.util.List;

public class TestAllTo_Do_List {

    // ---------------------------------------------------------
    // 🔹 SECTION 1: ทดสอบคลาส Task
    // ---------------------------------------------------------
    private Task task;

    // สร้าง Task ตัวอย่างก่อนเริ่มการทดสอบแต่ละกรณี
    @Before
    public void setUpTask() {
        task = new Task("Do Homework");
    }

    // ทดสอบการสร้าง Task ปกติ
    @Test
    public void testCreateTask() {
        assertEquals("Do Homework", task.getTitle());
        assertFalse(task.isDone()); // ยังไม่เสร็จตอนเริ่มต้น
    }

    // ชื่อว่าง -> ต้อง error
    @Test(expected = IllegalArgumentException.class)
    public void testEmptyTitle() {
        new Task("");
    }

    // ชื่อเป็น null -> ต้อง error
    @Test(expected = IllegalArgumentException.class)
    public void testNullTitle() {
        new Task(null);
    }

    // ชื่อเป็นช่องว่าง -> ต้อง error
    @Test(expected = IllegalArgumentException.class)
    public void testWhitespaceTitle() {
        new Task("   ");
    }

    // เปลี่ยนสถานะงานจากไม่เสร็จ → เสร็จ → ไม่เสร็จ
    @Test
    public void testMarkDoneAndUndone() {
        assertFalse(task.isDone());
        task.markDone();
        assertTrue(task.isDone());
        task.markUndone();
        assertFalse(task.isDone());
    }

    // สลับสถานะหลายครั้ง
    @Test
    public void testToggleSeveralTimes() {
        for (int i = 0; i < 3; i++) {
            task.markDone();
            assertTrue(task.isDone());
            task.markUndone();
            assertFalse(task.isDone());
        }
    }

    // ทดสอบหลาย Task แยกกันได้
    @Test
    public void testMultipleTasks() {
        Task t1 = new Task("Read Book");
        Task t2 = new Task("Do Exercise");
        t1.markDone();
        assertTrue(t1.isDone());
        assertFalse(t2.isDone());
    }

    // ---------------------------------------------------------
    // 🔹 SECTION 2: ทดสอบคลาส User
    // ---------------------------------------------------------
    private User user;
    private Task task1, task2, task3;

    // เตรียม User และ Task ก่อนการทดสอบ
    @Before
    public void setUpUser() {
        user = new User("Saowaluck");
        task1 = new Task("Do Homework");
        task2 = new Task("Read Exam Book");
        task3 = new Task("Go Running");
    }

    // การสร้างผู้ใช้ถูกต้อง
    @Test
    public void testCreateUser() {
        assertNotNull(user);
        assertEquals("Saowaluck", user.getName());
        assertTrue(user.getTasks().isEmpty());
    }

    // ชื่อผู้ใช้ไม่ถูกต้อง
    @Test(expected = IllegalArgumentException.class)
    public void testEmptyUserName() {
        new User("");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullUserName() {
        new User(null);
    }

    // เพิ่ม Task ให้ User ได้
    @Test
    public void testAddTask() {
        user.addTask(task1);
        assertEquals(1, user.getTasks().size());
        assertEquals(task1, user.getTasks().get(0));
    }

    // เพิ่ม Task ที่เป็น null ต้อง error
    @Test(expected = IllegalArgumentException.class)
    public void testAddNullTask() {
        user.addTask(null);
    }

    // ลบ Task ที่มีอยู่ใน list ได้
    @Test
    public void testRemoveTask() {
        user.addTask(task1);
        user.addTask(task2);
        user.removeTask("Read Exam Book");
        assertEquals(1, user.getTasks().size());
        assertEquals("Do Homework", user.getTasks().get(0).getTitle());
    }

    // ลบ Task ที่ไม่พบ -> ไม่ error
    @Test
    public void testRemoveTask_NotFound() {
        user.addTask(task1);
        user.removeTask("Cooking");
        assertEquals(1, user.getTasks().size());
    }

    // ลบโดยไม่สนตัวพิมพ์ใหญ่/เล็ก
    @Test
    public void testRemoveTask_CaseInsensitive() {
        user.addTask(task1);
        user.addTask(task2);
        user.removeTask("read exam book");
        assertEquals(1, user.getTasks().size());
    }

    // ลบหลาย Task พร้อมกัน
    @Test
    public void testRemoveMultipleTasks() {
        user.addTask(task1);
        user.addTask(task2);
        user.addTask(task3);
        user.removeTask("Do Homework");
        user.removeTask("Go Running");
        List<Task> tasks = user.getTasks();
        assertEquals(1, tasks.size());
        assertEquals("Read Exam Book", tasks.get(0).getTitle());
    }

    // ตรวจว่า list งานสามารถแก้ไขได้ (mutable)
    @Test
    public void testGetTasksMutable() {
        user.addTask(task1);
        List<Task> list = user.getTasks();
        list.add(task2);
        assertEquals(2, user.getTasks().size());
    }

    // ลบทุกงานได้
    @Test
    public void testRemoveAllTasks() {
        user.addTask(task1);
        user.addTask(task2);
        user.getTasks().clear();
        assertTrue(user.getTasks().isEmpty());
    }

    // ---------------------------------------------------------
    // 🔹 SECTION 3: ทดสอบคลาส TaskManager
    // ---------------------------------------------------------
    private TaskManager manager;
    private User user1, user2;

    // เตรียมข้อมูลก่อนทดสอบ
    @Before
    public void setUpManager() {
        manager = new TaskManager();
        user1 = new User("Saowaluck");
        user2 = new User("Naramon Sirakun");
    }

    // เพิ่มผู้ใช้ในระบบ
    @Test
    public void testAddUser() {
        manager.addUser(user1);
        assertEquals(user1, manager.findUser("Saowaluck"));
    }

    // เพิ่ม user ที่เป็น null ต้อง error
    @Test(expected = IllegalArgumentException.class)
    public void testAddNullUser() {
        manager.addUser(null);
    }

    // ค้นหาผู้ใช้จากชื่อ
    @Test
    public void testFindUser() {
        manager.addUser(user1);
        manager.addUser(user2);
        User found = manager.findUser("Naramon Sirakun");
        assertNotNull(found);
        assertEquals("Naramon Sirakun", found.getName());
    }

    // ค้นหาผู้ใช้ไม่พบ -> คืนค่า null
    @Test
    public void testFindUser_NotFound() {
        manager.addUser(user1);
        assertNull(manager.findUser("Nisarat Kawpok"));
    }

    // เพิ่มผู้ใช้ชื่อซ้ำ -> ระบบไม่พัง
    @Test
    public void testAddDuplicateUser() {
        manager.addUser(user1);
        manager.addUser(new User("Saowaluck")); // ซ้ำชื่อ
        assertNotNull(manager.findUser("Saowaluck"));
    }
}
