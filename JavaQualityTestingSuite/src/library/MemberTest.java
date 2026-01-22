package library;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;
import java.util.List;

public class MemberTest {
    private Member member;
    private Book book1;
    private Book book2;

    @Before
    public void setUp() {
        member = new Member("Saowaluck");
        book1 = new Book("Software testing", "Yogesh Singh");
        book2 = new Book("AI Basics", "John Doe");
    }

    @Test
    public void CreateMemberTest() {
        assertNotNull(member);
        assertEquals("Saowaluck", member.getName());
        assertTrue(member.getBorrowedBooks().isEmpty());
    }

    @Test(expected = IllegalArgumentException.class)
    public void MemberTest_EmptyName() {
        new Member("");
    }

    @Test(expected = IllegalArgumentException.class)
    public void MemberTest_NullName() {
        new Member(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void MemberTest_WhitespaceName() {
        new Member("   ");
    }

    @Test
    public void borrowBookTest() {
        member.borrowBook(book1);
        assertTrue(book1.isBorrowed());
        assertEquals(1, member.getBorrowedBooks().size());
        assertEquals(book1, member.getBorrowedBooks().get(0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void borrowBookTest_Null() {
        member.borrowBook(null);
    }

    @Test
    public void returnBookTest() {
        member.borrowBook(book1);
        assertTrue(book1.isBorrowed());

        member.returnBook(book1);
        assertFalse(book1.isBorrowed());
        assertTrue(member.getBorrowedBooks().isEmpty());
    }

    @Test
    public void returnBook_NotBorrowed_NoEffect() {
        member.returnBook(book1);
        assertTrue(member.getBorrowedBooks().isEmpty());
        assertFalse(book1.isBorrowed());
    }

    @Test
    public void borrowMultipleBooksTest() {
        member.borrowBook(book1);
        member.borrowBook(book2);
        assertEquals(2, member.getBorrowedBooks().size());
        assertTrue(member.getBorrowedBooks().contains(book1));
        assertTrue(member.getBorrowedBooks().contains(book2));
    }

    @Test
    public void getBorrowedBooks_ModifiableListReflectsChanges() {
        member.borrowBook(book1);
        List<Book> books = member.getBorrowedBooks();
        books.clear(); // ลบจากภายนอก
        assertTrue(member.getBorrowedBooks().isEmpty());
    }

    @Test
    public void returnOneOfMultipleBooksTest() {
        member.borrowBook(book1);
        member.borrowBook(book2);
        assertEquals(2, member.getBorrowedBooks().size());

        member.returnBook(book1);
        assertFalse(book1.isBorrowed());
        assertEquals(1, member.getBorrowedBooks().size());
        assertTrue(member.getBorrowedBooks().contains(book2));
    }

    @Test
    public void getName_CalledMultipleTimes() {
        assertEquals("Saowaluck", member.getName());
        assertEquals("Saowaluck", member.getName());
        assertEquals("Saowaluck", member.getName());
    }
}
