import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Main library class managing books, members, and loans.
 * Provides operations for adding books, registering members,
 * lending books, returning books, and searching by title.
 */
public class Library {
              private List<Book> books;
              private List<Member> members;
              private List<Loan> loans;

              public Library() {
                            this.books = new ArrayList<>();
                            this.members = new ArrayList<>();
                            this.loans = new ArrayList<>();
              }

              public void addBook(Book book) {
                            books.add(book);
                            System.out.println("Book added: " + book.getTitle());
              }

              public void registerMember(Member member) {
                            members.add(member);
                            System.out.println("Member registered: " + member.getName());
              }

              /**
               * Lends a book to a member.
               * Enforces "at most one active loan per book" rule.
               * Attempting to lend a book that is already on loan is rejected gracefully.
               * 
               * @param isbn     The ISBN of the book to lend
               * @param memberId The ID of the member borrowing the book
               * @return true if lending successful, false otherwise
               */
              public boolean lendBook(String isbn, String memberId) {
                            // Find the book by ISBN
                            Book book = findBookByIsbn(isbn);
                            if (book == null) {
                                          System.out.println("Error: Book with ISBN " + isbn + " not found.");
                                          return false;
                            }

                            // ENFORCE THE RULE: Check if book is available
                            // If not available, reject gracefully with a clear message
                            if (!book.isAvailable()) {
                                          System.out.println("Error: Book \"" + book.getTitle()
                                                                      + "\" is currently on loan.");
                                          System.out.println("This book cannot be lent until it is returned.");
                                          return false;
                            }

                            // Find the member by ID
                            Member member = findMemberById(memberId);
                            if (member == null) {
                                          System.out.println("Error: Member with ID " + memberId + " not found.");
                                          return false;
                            }

                            // Create the loan (this automatically sets book to unavailable)
                            Loan loan = new Loan(member, book);
                            loans.add(loan);

                            System.out.println("Success: Book \"" + book.getTitle() + "\" lent to " + member.getName());
                            System.out.println("Due date: " + loan.getDueDate());
                            return true;
              }

              /**
               * Returns a book to the library.
               * A book can only be returned if it is currently on loan.
               * 
               * @param isbn The ISBN of the book to return
               * @return true if return successful, false otherwise
               */
              public boolean returnBook(String isbn) {
                            // Find the book by ISBN
                            Book book = findBookByIsbn(isbn);
                            if (book == null) {
                                          System.out.println("Error: Book with ISBN " + isbn + " not found.");
                                          return false;
                            }

                            // Check if the book is actually on loan
                            // If the book is available, it cannot be returned
                            if (book.isAvailable()) {
                                          System.out.println("Error: Book \"" + book.getTitle() + "\" is not on loan.");
                                          System.out.println("This book is already available in the library.");
                                          return false;
                            }

                            // Find the active loan for this book
                            Loan activeLoan = null;
                            for (Loan loan : loans) {
                                          if (loan.getBook().equals(book)) {
                                                        activeLoan = loan;
                                                        break;
                                          }
                            }

                            if (activeLoan == null) {
                                          System.out.println("Error: Book is marked as unavailable but no active loan found.");
                                          return false;
                            }

                            // Return the book - make it available again
                            book.setAvailable(true);

                            // Remove the loan from the member's list
                            activeLoan.getMember().removeLoan(activeLoan);

                            System.out.println("Success: Book \"" + book.getTitle() + "\" returned by "
                                                        + activeLoan.getMember().getName());
                            return true;
              }

              public Book searchBookByTitle(String title) {
                            for (Book book : books) {
                                          if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                                                        return book;
                                          }
                            }
                            return null;
              }

              private Book findBookByIsbn(String isbn) {
                            for (Book book : books) {
                                          if (book.getIsbn().equals(isbn)) {
                                                        return book;
                                          }
                            }
                            return null;
              }

              private Member findMemberById(String memberId) {
                            for (Member member : members) {
                                          if (member.getMemberId().equals(memberId)) {
                                                        return member;
                                          }
                            }
                            return null;
              }

              public List<Book> getBooks() {
                            return books;
              }

              public List<Member> getMembers() {
                            return members;
              }

              public List<Loan> getLoans() {
                            return loans;
              }

              public void printLibraryState() {
                            System.out.println("\n=== LIBRARY STATE ===");

                            System.out.println("\n--- Books ---");
                            if (books.isEmpty()) {
                                          System.out.println("No books in library.");
                            } else {
                                          for (Book book : books) {
                                                        System.out.println(book);
                                          }
                            }

                            System.out.println("\n--- Members ---");
                            if (members.isEmpty()) {
                                          System.out.println("No members registered.");
                            } else {
                                          for (Member member : members) {
                                                        System.out.println(member);
                                          }
                            }

                            System.out.println("\n--- Active Loans ---");
                            boolean hasActiveLoans = false;
                            for (Loan loan : loans) {
                                          if (!loan.getBook().isAvailable()) {
                                                        System.out.println(loan);
                                                        hasActiveLoans = true;
                                          }
                            }
                            if (!hasActiveLoans) {
                                          System.out.println("No active loans.");
                            }
                            System.out.println("=====================\n");
              }
}