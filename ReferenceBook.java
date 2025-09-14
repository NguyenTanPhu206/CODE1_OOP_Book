package Code1_OOP_Book;

public class ReferenceBook extends Book {
    private String publisher;
    public ReferenceBook(String id, String title, double basePrice, String publisher){
        super(id,title, basePrice);
        this.publisher = publisher;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    @Override
    public void displayDetails() {
        System.out.println("ReferenceBook - ID: " + getId() + ", Title: " + getTitle() + ", Bsae Price: " + getBasePrice() + ", Publisher: " + publisher); 
    }

    @Override
    public boolean updateBookById(String id) {
        return super.updateBookById(id); 
    }

    @Override
    public void addBook(Book book) {
        
    }
    @Override
    public double calculatePrice(){
        return getBasePrice()*1.20;
    }
    
}
