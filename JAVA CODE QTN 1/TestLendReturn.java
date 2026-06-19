/**
 * Test class for part (c) to demonstrate lendBook and returnBook 
 * with the "at most one active loan per book" rule enforcement.
 */
public class TestLendReturn {
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("    TESTING LEND/RETURN WITH RULE ENFORCEMENT");
        System.out.println("=================================================\n");
        
        // Create library
        LibraryWithLend library = new LibraryWithLend();
        
        // Create books
        Book book1 = new Book("978-0-321-35103-2", "Data Structures and Algorithms", "Robert Lafore");
        Book book2 = new Book("978-0-262-53305-6", "Introduction to Algorithms", "Thomas Cormen");
        Book book3 = new Book("978-0-596-00012-6", "Head First Java", "Kathy Sierra");
        
        // Create members
        Member member1 = new Member("STU101", "Sarah Williams");
        Member member2 = new Member("STU102", "James Anderson");
        
        // Add books and register members
        System.out.println("--- Adding Books ---");
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        
        System.out.println("\n--- Registering Members ---");
        library.registerMember(member1);
        library.registerMember(member2);
        
        // Print initial state
        library.printLibraryState();
        
        System.out.println("=== TEST 1: Successful Lending ===\n");
        System.out.println("Sarah borrows 'Data Structures and Algorithms'");
        library.lendBook("978-0-321-35103-2", "STU101");
        
        System.out.println("\n=== STATE AFTER LENDING ===");
        library.printLibraryState();
        
        System.out.println("=== TEST 2: Attempt to Lend Already Loaned Book (REJECTED) ===\n");
        System.out.println("James attempts to borrow 'Data Structures and Algorithms'");
        System.out.println("(This should be REJECTED - book is already on loan)\n");
        library.lendBook("978-0-321-35103-2", "STU102");
        
        System.out.println("\n=== STATE AFTER REJECTED LENDING (Should be unchanged) ===");
        library.printLibraryState();
        
        System.out.println("=== TEST 3: Successful Return ===\n");
        System.out.println("Sarah returns 'Data Structures and Algorithms'");
        library.returnBook("978-0-321-35103-2");
        
        System.out.println("\n=== STATE AFTER RETURN ===");
        library.printLibraryState();
        
        System.out.println("=== TEST 4: Attempt to Return Book Not on Loan (REJECTED) ===\n");
        System.out.println("Sarah attempts to return 'Data Structures and Algorithms' again");
        System.out.println("(This should be REJECTED - book is already available)\n");
        library.returnBook("978-0-321-35103-2");
        
        System.out.println("\n=== FINAL STATE ===");
        library.printLibraryState();
        
        System.out.println("=================================================");
        System.out.println("              TEST COMPLETED");
        System.out.println("=================================================");
    }
}