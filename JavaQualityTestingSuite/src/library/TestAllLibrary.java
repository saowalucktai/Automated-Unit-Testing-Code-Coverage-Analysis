package library;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
//import java.time.LocalDate;
//import java.util.List;

public class TestAllLibrary {

    private Book book;
    private Member member;
    private Library library;
    private Book b1;

    @Before
    public void setUp() {
        book = new Book("Software testing", "Yogesh Singh");
        member = new Member("Saowaluck");
        // แก้ไขชื่อให้ตรงกันเพื่อไม่ให้เกิด Error
        library = new Library("Kasetsart Library"); 
        b1 = new Book("Java Programming", "John Doe");
        library.addBook(b1);
    }

    @Test
    public void testLibraryName() {
        assertEquals("Kasetsart Library", library.getName());
    }

    @Test
    public void testBookInitialState() {
        assertEquals("Software testing", book.getTitle());
        assertFalse(book.isBorrowed());
    }

    @Test
    public void testMemberInitialState() {
        assertEquals("Saowaluck", member.getName());
    }

    @Test
    public void testAvailableBookCount() {
        assertEquals(1, library.getAvailableBookCount());
    }
}