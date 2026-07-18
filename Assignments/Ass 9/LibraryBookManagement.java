final class LibraryBook { // final class - cannot be inherited
    final String isbn; // final variable - cannot be reassigned once set
    String title;
    String author;
    double price;
 
    LibraryBook(String isbn, String title, String author, double price) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
    }
 
    final void displayDetails() { // final method - cannot be overridden
        System.out.println("ISBN   : " + isbn);
        System.out.println("Title  : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price  : Rs. " + price);
    }
}
 
public class LibraryBookManagement {
    public static void main(String[] args) {
        LibraryBook book1 = new LibraryBook("978-0134685991", "Effective Java", "Joshua Bloch", 899.0);
        LibraryBook book2 = new LibraryBook("978-0596009205", "Head First Design Patterns", "Eric Freeman", 749.0);
 
        book1.displayDetails();
        System.out.println();
        book2.displayDetails();
 
        // book1.isbn = "978-0000000000"; // Not allowed - compile-time error
    }
}
