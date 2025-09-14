package Code1_OOP_Book;

import java.util.Scanner;

public class Processor {

    public static void main(String[] args) {
        BookList bookList = new BookList();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Book Management System ===");
            System.out.println("1. Add new textbook");
            System.out.println("2. Add new reference book");
            System.out.println("3. Update book by id");
            System.out.println("4. Delete book by id");
            System.out.println("5. Find book by id");
            System.out.println("6. Display all books");
            System.out.println("7. Find the most expensive book");
            System.out.println("8. Count the total number of TextBooks and ReferenceBooks");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    String id1 = sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title1 = sc.nextLine();
                    System.out.print("Enter Base Price: ");
                    double price1 = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter Subject: ");
                    String subject = sc.nextLine();
                    TextBook textBook = new TextBook(id1, title1, price1, subject);
                    bookList.addBook(textBook);
                    System.out.println("TextBook added successfully.");
                    break;
                case 2:
                    System.out.print("Enter ID: ");
                    String id2 = sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title2 = sc.nextLine();
                    System.out.print("Enter Base Price: ");
                    double price2 = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter Publisher: ");
                    String publisher = sc.nextLine();
                    ReferenceBook refBook = new ReferenceBook(id2, title2, price2, publisher);
                    bookList.addBook(refBook);
                    System.out.println("ReferenceBook added successfully.");
                    break;
                case 3:
                    System.out.print("Enter ID to update: ");
                    String updateId = sc.nextLine();
                    boolean updated = bookList.updateBookById(updateId);
                    if (updated) {
                        System.out.println("Book updated successfully.");
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter ID to delete: ");
                    String deleteId = sc.nextLine();
                    boolean deleted = bookList.deleteBookById(deleteId);
                    if (deleted) {
                        System.out.println("Book deleted successfully.");
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;
                case 5:
                    System.out.print("Enter ID to find: ");
                    String findId = sc.nextLine();
                    Book found = bookList.findBookById(findId);
                    if (found != null) {
                        found.displayDetails();
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;
                case 6:
                    bookList.displayAllBooks();
                    break;
                case 7:
                    Book mostExp = bookList.findMostExpensiveBook();
                    if (mostExp != null) {
                        System.out.println("Most expensive book:");
                        mostExp.displayDetails();
                    } else {
                        System.out.println("No books available.");
                    }
                    break;
                case 8:
                    bookList.countBooks();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }
}
