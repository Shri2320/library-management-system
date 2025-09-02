import java.util.ArrayList;

public class Book {
    private int id;
    private String name;
    private String author;
    private String edition;
    private int totalQuantity;
    private int availableBooks;
    public Book(int id, String name, String author, String edition, int totalQuantity) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.edition = edition;
        this.totalQuantity = totalQuantity;
        this.availableBooks = totalQuantity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getEdition() {
        return edition;
    }

    public void setEdition(String edition) {
        this.edition = edition;
    }

    public int getTotalQuantity() {
        return totalQuantity;
    }

    public void setTotalQuantity(int totalQuantity) {
        this.totalQuantity = totalQuantity;
    }

    public int getAvailableBooks() {
        return availableBooks;
    }

    public void setAvailableBooks(int availableBooks) {
        this.availableBooks = availableBooks;
    }

    public void borrow(){
        if(availableBooks!=0){
            availableBooks--;
            System.out.println("Here take your book");
        }else{
            System.out.println("Sorry this book is not available right now");
        }
    }
    public void returnBook(){
        availableBooks++;
    }

    @Override
    public String toString() {
        return "Book Id:" + id + " | " +
                "Book name:" + name + " | " +
                "Author:" + author + " | " +
                "Edition:" + edition + " | " +
                "AvailableBooks:" + availableBooks ;
    }
}
