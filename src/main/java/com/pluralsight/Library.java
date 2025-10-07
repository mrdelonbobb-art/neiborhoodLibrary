package com.pluralsight;

import java.util.ArrayList;
import java.util.Scanner;

public class Library {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();

        // Add books to the list
        books.add(new Book(1, "978-0451524935", "1984"));
        books.add(new Book(2, "978-0140449266", "The Odyssey"));
        books.add(new Book(3, "978-0061120084", "To Kill a Mockingbird"));
        books.add(new Book(4, "978-0307277671", "The Road"));
        books.add(new Book(5, "978-0439136365", "Harry Potter and the Prisoner of Azkaban"));
        books.add(new Book(6, "978-0141439600", "Jane Eyre"));
        books.add(new Book(7, "978-0743273565", "The Great Gatsby"));
        books.add(new Book(8, "978-0141182803", "Animal Farm"));
        books.add(new Book(9, "978-1593080204", "The Art of War"));
        books.add(new Book(10, "978-0307387899", "The Kite Runner"));
        books.add(new Book(11, "978-0142415436", "The Giver"));
        books.add(new Book(12, "978-0679785897", "Pride and Prejudice"));
        books.add(new Book(13, "978-0307588371", "The Girl with the Dragon Tattoo"));
        books.add(new Book(14, "978-0743482745", "Romeo and Juliet"));
        books.add(new Book(15, "978-0316769488", "The Catcher in the Rye"));
        books.add(new Book(16, "978-0140447934", "Crime and Punishment"));
        books.add(new Book(17, "978-0156012195", "The Little Prince"));
        books.add(new Book(18, "978-0553293357", "Dune"));
        books.add(new Book(19, "978-0060850524", "Brave New World"));
        books.add(new Book(20, "978-0307269751", "Life of Pi"));

        boolean exit = false;

        while (!exit) {
            System.out.println("\n=== Library Home Screen ===");
            System.out.println("1. Show Available Books");
            System.out.println("2. Show Checked Out Books");
            System.out.println("3. Exit");
            System.out.print("Choose an option (1-3): ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    showAvailableBooks(scanner, books);
                    break;
                case "2":
                    showCheckedOutBooks(scanner, books);
                    break;
                case "3":
                    exit = true;
                    System.out.println("Exiting the Library. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }

        scanner.close();
    }

    private static void showAvailableBooks(Scanner scanner, ArrayList<Book> books) {
        System.out.println("\n--- Available Books ---");
        boolean anyAvailable = false;
        for (Book book : books) {
            if (!book.isCheckedOut()) {
                System.out.println(book);
                anyAvailable = true;
            }
        }
        if (!anyAvailable) {
            System.out.println("No books are currently available.");
            return;
        }

        System.out.print("\nEnter the ID of the book to check out, or type 0 to return: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            if (id == 0) return;

            Book bookToCheckOut = findBookById(books, id);
            if (bookToCheckOut == null) {
                System.out.println("Invalid book ID.");
            } else if (bookToCheckOut.isCheckedOut()) {
                System.out.println("Sorry, that book is already checked out.");
            } else {
                System.out.print("Enter your name: ");
                String name = scanner.nextLine();
                bookToCheckOut.checkOut(name);
                System.out.println("You have checked out \"" + bookToCheckOut.getTitle() + "\".");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }

    private static void showCheckedOutBooks(Scanner scanner, ArrayList<Book> books) {
        System.out.println("\n--- Checked Out Books ---");
        boolean anyCheckedOut = false;
        for (Book book : books) {
            if (book.isCheckedOut()) {
                System.out.println(book.toStringCheckedOut());
                anyCheckedOut = true;
            }
        }
        if (!anyCheckedOut) {
            System.out.println("No books are currently checked out.");
            return;
        }

        System.out.print("\nEnter 'C' to check in a book, or 'X' to return: ");
        String input = scanner.nextLine().trim().toUpperCase();
        if (input.equals("C")) {
            System.out.print("Enter the ID of the book to check in: ");
            try {
                int id = Integer.parseInt(scanner.nextLine());
                Book bookToCheckIn = findBookById(books, id);
                if (bookToCheckIn == null) {
                    System.out.println("Invalid book ID.");
                } else if (!bookToCheckIn.isCheckedOut()) {
                    System.out.println("That book is not checked out.");
                } else {
                    bookToCheckIn.checkIn();
                    System.out.println("You have checked in \"" + bookToCheckIn.getTitle() + "\".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static Book findBookById(ArrayList<Book> books, int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }
}