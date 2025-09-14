package Code1_OOP_Book;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BookList {
    private List<Book> bookList;
    public BookList(){
        this.bookList = new ArrayList<>();
    }

    public List<Book> getBookList() {
        return bookList;
    }

    public void setBookList(List<Book> bookList) {
        this.bookList = bookList;
    }
    public void addBook(Book book){
        bookList.add(book);
    }
    public boolean deleteBookById(String id) {
    for (Book book : bookList) {
        if (book.getId().equals(id)) {
            bookList.remove(book);
            return true;
        }
    }
    return false;
}
    public boolean updateBookById(String id){
        Scanner scanner = new Scanner(System.in);
        for(Book book : bookList){
            if(book.getId().equals(id)){
                System.out.print("Enter new title: ");
                String newTitle = scanner.nextLine();
                book.setTitle(newTitle);
                
                System.out.print("Enter new base price: ");
                double newPrice = scanner.nextDouble();
                scanner.nextLine();
                book.setBasePrice(newPrice);
                
                if(book instanceof TextBook){
                    System.out.print("Enter new subject: ");
                    ((TextBook)book).setSubject(scanner.nextLine());
                }else if(book instanceof ReferenceBook){
                    System.out.print("Enter new publisher: ");
                    ((ReferenceBook)book).setPublisher(scanner.nextLine());
                }
                return true;
            }
        }
        return false;
    }
    public Book findBookById(String id) {
        for (Book book : bookList) {
            if (book.getId().equals(id)) {
                return book;
            }
        }
        return null;
    }

    public void displayAllBooks() {
        if (bookList.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        for (Book book : bookList) {
            book.displayDetails();
        }
    }

    public Book findMostExpensiveBook() {
        if (bookList.isEmpty()) {
            return null;
        }
        Book maxBook = bookList.get(0);
        double maxPrice = maxBook.calculatePrice();
        for (Book book : bookList) {
            double price = book.calculatePrice();
            if (price > maxPrice) {
                maxPrice = price;
                maxBook = book;
            }
        }
        return maxBook;
    }

    public void countBooks() {
        int textCount = 0;
        int refCount = 0;
        for (Book book : bookList) {
            if (book instanceof TextBook) {
                textCount++;
            } else if (book instanceof ReferenceBook) {
                refCount++;
            }
        }
        System.out.println("Total TextBooks: " + textCount);
        System.out.println("Total ReferenceBooks: " + refCount);
    }
}
