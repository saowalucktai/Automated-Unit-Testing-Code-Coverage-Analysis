package library;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;
import java.time.LocalDate;

public class LoanTest {
    private Book book;
    private Member member;
    private Loan loan;

    @Before
    public void setUp() {
        book = new Book("Software testing", "Yogesh Singh");
        member = new Member("Saowaluck");
        member.borrowBook(book);
        loan = new Loan(book, member);
    }

    @Test
    public void createLoanTest() {
        assertNotNull(loan);
        assertEquals(book, loan.getBook());
        assertEquals(member, loan.getMember());
        assertNotNull(loan.getBorrowDate());
        assertNull(loan.getReturnDate());
        assertTrue(book.isBorrowed());
    }

    @Test(expected = IllegalArgumentException.class)
    public void LoanTest_NullBook() {
        new Loan(null, member);
    }

    @Test(expected = IllegalArgumentException.class)
    public void LoanTest_NullMember() {
        new Loan(book, null);
    }

    @Test
    public void returnBookTest() {
        assertNull(loan.getReturnDate());
        loan.returnBook();
        assertNotNull(loan.getReturnDate());
        assertFalse(book.isBorrowed());
    }

    @Test
    public void returnBook_CalledMultipleTimes_ShouldNotThrowError() {
        loan.returnBook();
        LocalDate firstDate = loan.getReturnDate();
        loan.returnBook(); // เรียกซ้ำ
        assertNotNull(loan.getReturnDate());
        assertEquals(firstDate, loan.getReturnDate());
        assertFalse(book.isBorrowed());
    }

    @Test
    public void getBorrowDate_ShouldBeToday() {
        LocalDate today = LocalDate.now();
        assertEquals(today, loan.getBorrowDate());
    }

    @Test
    public void getterMethods_ShouldReturnSameObjects() {
        assertEquals(book, loan.getBook());
        assertEquals(member, loan.getMember());
        assertNull(loan.getReturnDate());
    }

    @Test
    public void returnBook_WhenBookNotInMemberList_ShouldStillSetReturnDate() {
        Book anotherBook = new Book("AI Basics", "John Doe");
        Loan anotherLoan = new Loan(anotherBook, member);
        assertNull(anotherLoan.getReturnDate());
        anotherLoan.returnBook();
        assertNotNull(anotherLoan.getReturnDate());
        assertFalse(anotherBook.isBorrowed());
    }
}
