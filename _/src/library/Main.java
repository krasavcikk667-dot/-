package library;

import java.util.Scanner;

public class Main {
    private static void printBook(Book book) {
        System.out.println(book.describe() + " | available copies: " + book.getCopies());
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Book first = new Book();
        System.out.print("Enter book title: ");
        first.setTitle(input.nextLine());
        System.out.print("Enter author: ");
        first.setAuthor(input.nextLine());
        System.out.print("Enter number of copies: ");
        int copies = 0;
        try {
            copies = Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Using 0 copies.");
        }
        first.setCopies(copies);

        System.out.println("\nBefore modification");
        printBook(first);
        first.setCopies(first.getCopies() + 1);
        System.out.println("After modification");
        printBook(first);
        System.out.println("Borrow successful: " + first.borrow());
        printBook(first);

        Member member = new Member("Alex", 0, true);
        System.out.println("\nMember: " + member.getName());
        System.out.println("Can borrow: " + member.canBorrow());
        System.out.println("Loan added: " + member.addLoan());
        System.out.println("Loan count: " + member.getLoanCount());

        Shelf shelf = new Shelf("Fiction", 10, 4);
        System.out.println("\nShelf: " + shelf.getSection());
        System.out.println("Free spaces: " + shelf.freeSpace());
        System.out.println("Space reserved: " + shelf.reserveSpace());
        System.out.println("Occupied: " + shelf.getOccupied());

        Book[] books = {
            first,
            new Book("The Hobbit", "J. R. R. Tolkien", 3),
            new Book("Dune", "Frank Herbert", 2)
        };
        System.out.println("\nLibrary books");
        for (Book book : books) {
            printBook(book);
        }
        System.out.println("Book objects created: " + Book.getCount());
        input.close();
    }
}
