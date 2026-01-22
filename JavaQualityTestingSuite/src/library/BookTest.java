package library;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;

public class BookTest {
    private Book book;

    @Before
    public void setUp() {
        book = new Book("Software testing", "Yogesh Singh");
    }

    @Test
    public void createBook_InitialState() {
        assertEquals("Software testing", book.getTitle());
        assertEquals("Yogesh Singh", book.getAuthor());
        assertFalse(book.isBorrowed());
    }

    @Test(expected = IllegalArgumentException.class)
    public void createBook_EmptyTitleThrowsException() {
        new Book("", "Unknown");
    }

    @Test(expected = IllegalArgumentException.class)
    public void createBook_NullTitleThrowsException() {
        new Book(null, "Unknown");
    }

    @Test(expected = IllegalArgumentException.class)
    public void createBook_WhitespaceTitleThrowsException() {
        new Book("   ", "Anonymous");
    }

    @Test
    public void borrowBook_SuccessfullyMarksAsBorrowed() {
        assertFalse(book.isBorrowed());
        book.borrow();
        assertTrue(book.isBorrowed());
        assertEquals("Software testing", book.getTitle());
        assertEquals("Yogesh Singh", book.getAuthor());
    }

    @Test(expected = IllegalStateException.class)
    public void borrowBook_ThrowsExceptionWhenAlreadyBorrowed() {
        book.borrow();
        book.borrow();
    }

    @Test
    public void returnBook_AfterBorrowed_MarksAsNotBorrowed() {
        book.borrow();
        assertTrue(book.isBorrowed());
        book.returnBook();
        assertFalse(book.isBorrowed());
    }

    @Test
    public void returnBook_WhenNotBorrowed_NoError() {
        assertFalse(book.isBorrowed());
        book.returnBook();
        assertFalse(book.isBorrowed());
    }

    @Test
    public void borrowReturnBorrowAgain_WorksCorrectly() {
        book.borrow();
        assertTrue(book.isBorrowed());
        book.returnBook();
        assertFalse(book.isBorrowed());
        book.borrow();
        assertTrue(book.isBorrowed());
    }

    @Test
    public void getters_AlwaysReturnSameValues() {
        assertEquals("Software testing", book.getTitle());
        assertEquals("Yogesh Singh", book.getAuthor());
        book.borrow();
        assertEquals("Software testing", book.getTitle());
        assertEquals("Yogesh Singh", book.getAuthor());
        book.returnBook();
        assertEquals("Software testing", book.getTitle());
        assertEquals("Yogesh Singh", book.getAuthor());
    }

    @Test
    public void createBook_WithNullAuthorStillValid() {
        Book b = new Book("AI Basics", null);
        assertEquals("AI Basics", b.getTitle());
        assertNull(b.getAuthor());
        assertFalse(b.isBorrowed());
    }

    @Test
    public void returnBook_CalledMultipleTimes_NoError() {
        book.returnBook();
        book.returnBook();
        assertFalse(book.isBorrowed());
    }

    @Test
    public void borrowAndReturnSequence_MultipleTransitions() {
        assertFalse(book.isBorrowed());
        book.borrow();
        assertTrue(book.isBorrowed());
        book.returnBook();
        assertFalse(book.isBorrowed());
        book.borrow();
        assertTrue(book.isBorrowed());
        book.returnBook();
        assertFalse(book.isBorrowed());
        // ตรวจซ้ำให้ IntelliJ นับทุกบรรทัดใน test class
        assertEquals("Software testing", book.getTitle());
    }
}
