package Code1_OOP_Book;

public class TextBook extends Book{
    private String subject;
    public TextBook(String id, String title, double basePrice, String subject){
        super(id, title, basePrice);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
    @Override
    public void addBook(Book book){
    }
    @Override
    public boolean updateBookById(String id){
        return super.updateBookById(id);
    }
    @Override
    public void displayDetails(){
        System.out.println("TextBook - ID: "+ getId() + ", Title: "+ getTitle()+", Base Price: "+ getBasePrice()+", Subject: "+ subject);
    }
    @Override
    public double calculatePrice(){
        return getBasePrice()*1.10;
    }
}
