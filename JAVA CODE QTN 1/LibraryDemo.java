/**
 * Demo class to test the library management system.
 * Creates members and books related to academic studies,
 * performs lend/return operations (including one that is rejected),
 * and prints the state of the library before and after.
 */
public class LibraryDemo {
              public static void main(String[] args) {
                            System.out.println("=================================================");
                            System.out.println("    UNIVERSITY LIBRARY MANAGEMENT SYSTEM");
                            System.out.println("=================================================\n");

                            Library library = new Library();

                            // Study-related books
                            Book book1 = new Book("978-0-321-35103-2", "Data Structures and Algorithms",
                                                        "Robert Lafore");
                            Book book2 = new Book("978-0-262-53305-6", "Introduction to Algorithms", "Thomas Cormen");
                            Book book3 = new Book("978-0-13-110362-7", "The C Programming Language", "Brian Kernighan");
                            Book book4 = new Book("978-0-596-00012-6", "Head First Java", "Kathy Sierra");
                            Book book5 = new Book("978-0-201-63461-0", "Design Patterns", "Erich Gamma");

                            // Student members
                            Member member1 = new Member("STU101", "Sarah Williams");
                            Member member2 = new Member("STU102", "James Anderson");

                            System.out.println("=== INITIAL STATE (Before Any Operations) ===");
                            System.out.println("\nAdding books to library...");
                            library.addBook(book1);
                            library.addBook(book2);
                            library.addBook(book3);
                            library.addBook(book4);
                            library.addBook(book5);

                            System.out.println("\nRegistering student members...");
                            library.registerMember(member1);
                            library.registerMember(member2);

                            library.printLibraryState();

                            System.out.println("=== LENDING OPERATIONS ===\n");

                            System.out.println("1. Sarah borrows 'Data Structures and Algorithms'");
                            library.lendBook("978-0-321-35103-2", "STU101");
                            System.out.println();

                            System.out.println("2. James borrows 'Introduction to Algorithms'");
                            library.lendBook("978-0-262-53305-6", "STU102");
                            System.out.println();

                            System.out.println("3. Sarah borrows 'Head First Java'");
                            library.lendBook("978-0-596-00012-6", "STU101");
                            System.out.println();

                            System.out.println("=== STATE AFTER LENDING ===");
                            library.printLibraryState();

                            System.out.println("=== REJECTED OPERATION (Rule Enforcement) ===\n");

                            System.out.println("4. James attempts to borrow 'Data Structures and Algorithms'");
                            System.out.println("   (already on loan with Sarah)");
                            System.out.println("   This should be REJECTED to enforce 'at most one active loan per book' rule\n");
                            library.lendBook("978-0-321-35103-2", "STU102");
                            System.out.println();

                            System.out.println("=== STATE AFTER REJECTED LENDING (Should be unchanged) ===");
                            library.printLibraryState();

                            System.out.println("=== RETURN OPERATIONS ===\n");

                            System.out.println("5. Sarah returns 'Data Structures and Algorithms'");
                            library.returnBook("978-0-321-35103-2");
                            System.out.println();

                            System.out.println("6. Sarah returns 'Head First Java'");
                            library.returnBook("978-0-596-00012-6");
                            System.out.println();

                            System.out.println("=== FINAL STATE (After All Operations) ===");
                            library.printLibraryState();

                            System.out.println("=== ADDITIONAL DEMONSTRATIONS ===\n");

                            System.out.println("Searching for book with title containing 'Algorithms':");
                            Book foundBook = library.searchBookByTitle("Algorithms");
                            if (foundBook != null) {
                                          System.out.println("Found: " + foundBook);
                            } else {
                                          System.out.println("Book not found.");
                            }
                            System.out.println();

                            System.out.println("Attempting to return 'Design Patterns' (not on loan):");
                            library.returnBook("978-0-201-63461-0");
                            System.out.println();

                            System.out.println("Attempting to lend book to non-existent member 'STU999':");
                            library.lendBook("978-0-201-63461-0", "STU999");
                            System.out.println();

                            System.out.println("Attempting to lend non-existent book with ISBN '000-0-000-00000-0':");
                            library.lendBook("000-0-000-00000-0", "STU101");
                            System.out.println();

                            System.out.println("=== FINAL BOOK STATUS ===");
                            for (Book book : library.getBooks()) {
                                          System.out.println(book);
                            }
                            System.out.println();

                            System.out.println("=== FINAL MEMBER STATUS ===");
                            for (Member member : library.getMembers()) {
                                          System.out.println(member);
                            }
                            System.out.println();

                            System.out.println("=================================================");
                            System.out.println("              DEMO COMPLETED");
                            System.out.println("=================================================");
              }
}