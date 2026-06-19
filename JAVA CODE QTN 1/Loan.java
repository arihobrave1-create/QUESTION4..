import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Represents a loan transaction connecting a member and a book.
 * Records borrow date and due date.
 */
public class Loan {
              private Member member;
              private Book book;
              private LocalDate borrowDate;
              private LocalDate dueDate;

              public Loan(Member member, Book book) {
                            this.member = member;
                            this.book = book;
                            this.borrowDate = LocalDate.now();
                            this.dueDate = LocalDate.now().plusDays(14);
                            book.setAvailable(false);
                            member.addLoan(this);
              }

              public Loan(Member member, Book book, LocalDate borrowDate, LocalDate dueDate) {
                            this.member = member;
                            this.book = book;
                            this.borrowDate = borrowDate;
                            this.dueDate = dueDate;
                            book.setAvailable(false);
                            member.addLoan(this);
              }

              public Member getMember() {
                            return member;
              }

              public Book getBook() {
                            return book;
              }

              public LocalDate getBorrowDate() {
                            return borrowDate;
              }

              public LocalDate getDueDate() {
                            return dueDate;
              }

              public void setMember(Member member) {
                            this.member = member;
              }

              public void setBook(Book book) {
                            this.book = book;
              }

              public void setBorrowDate(LocalDate borrowDate) {
                            this.borrowDate = borrowDate;
              }

              public void setDueDate(LocalDate dueDate) {
                            this.dueDate = dueDate;
              }

              @Override
              public String toString() {
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                            return "Loan [book=" + book.getTitle() + ", member=" + member.getName() +
                                                        ", borrowDate=" + borrowDate.format(formatter) +
                                                        ", dueDate=" + dueDate.format(formatter) + "]";
              }
}