package library;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class LibraryTest {
    private Library library;
    private Book book1;
    private Book book2;
    private Member member;

    @Before
    public void setUp() {
        library = new Library("Kasetsart Library");
        book1 = new Book("Java Programming", "John Doe");
        book2 = new Book("Python Basics", "Jane Smith");
        member = new Member("Saowaluck");

        library.addBook(book1);
        library.addBook(book2);
    }

    @Test
    public void CreateLibraryTest() {
        assertNotNull(library);
        assertEquals("Kasetsart Library", library.getName());
        assertFalse(library.getBooks().isEmpty());
    }

    @Test(expected = IllegalArgumentException.class)
    public void LibraryTest_EmptyName() {
        new Library("");
    }

    @Test(expected = IllegalArgumentException.class)
    public void LibraryTest_NullName() {
        new Library(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void LibraryTest_WhitespaceName() {
        new Library("   ");
    }

    @Test
    public void addBookTest() {
        assertEquals(2, library.getBooks().size());
        assertTrue(library.getBooks().contains(book1));
        assertTrue(library.getBooks().contains(book2));
    }

    @Test
    public void borrowBookTest() {
        Loan loan = library.borrowBook("Java Programming", member);
        assertNotNull(loan);
        assertTrue(book1.isBorrowed());
        assertFalse(book2.isBorrowed());
    }

    @Test(expected = IllegalStateException.class)
    public void borrowBookTest_NotFound() {
        library.borrowBook("Nonexistent Book", member);
    }

    @Test(expected = IllegalStateException.class)
    public void borrowBook_SameBookTwice_ShouldThrowError() {
        library.borrowBook("Java Programming", member);
        library.borrowBook("Java Programming", member);
    }

    @Test
    public void borrowBook_ShouldMarkBookAsBorrowed() {
        library.borrowBook("Python Basics", member);
        assertTrue(book2.isBorrowed());
    }

    @Test
    public void returnBookTest() {
        library.borrowBook(book1.getTitle(), member);
        library.returnBook(book1, member);
        assertFalse(book1.isBorrowed());
    }

    @Test
    public void returnBook_ShouldMakeBookAvailableAgain() {
        library.borrowBook("Java Programming", member);
        library.returnBook(book1, member);
        assertFalse(book1.isBorrowed());
        assertEquals(2, library.getAvailableBookCount());
    }

    @Test
    public void returnBook_BookNotLoaned_ShouldDoNothing() {
        library.returnBook(book1, member);
        assertFalse(book1.isBorrowed());
    }

    @Test
    public void getAvailableBookCountTest() {
        assertEquals(2, library.getAvailableBookCount());
        library.borrowBook(book1.getTitle(), member);
        assertEquals(1, library.getAvailableBookCount());
        library.returnBook(book1, member);
        assertEquals(2, library.getAvailableBookCount());
    }

    @Test
    public void borrowMultipleBooks_ShouldReduceAvailableCount() {
        library.borrowBook("Java Programming", member);
        library.borrowBook("Python Basics", member);
        assertEquals(0, library.getAvailableBookCount());
        assertTrue(book1.isBorrowed());
        assertTrue(book2.isBorrowed());
    }

    @Test
    public void getBooks_ShouldReturnMutableList() {
        int before = library.getBooks().size();
        library.getBooks().add(new Book("C Programming", "Dennis Ritchie"));
        assertEquals(before + 1, library.getBooks().size());
    }

    @Test
    public void borrowAndReturnMultipleTimes_ShouldWorkFine() {
        for (int i = 0; i < 2; i++) {
            library.borrowBook("Java Programming", member);
            library.returnBook(book1, member);
        }
        assertEquals(2, library.getAvailableBookCount());
        assertFalse(book1.isBorrowed());
    }

    @Test
    public void borrowReturnDifferentBooks_ShouldBehaveIndependently() {
        library.borrowBook("Java Programming", member);
        library.borrowBook("Python Basics", member);
        library.returnBook(book1, member);
        assertFalse(book1.isBorrowed());
        assertTrue(book2.isBorrowed());
        library.returnBook(book2, member);
        assertFalse(book2.isBorrowed());
    }
}
