import java.util.ArrayList;
import java.util.HashMap;

public class LibraryServices {
    HashMap<Integer ,Book > books = new HashMap<>();
    ArrayList<Integer> l = new ArrayList<>();
    public LibraryServices() {
        // Add new Book objects to the 'books' HashMap.
        // The key is the book's ID, and the value is the Book object itself.
        books.put(1, new Book(1, "The Great Gatsby", "F. Scott Fitzgerald", "1st", 10));
        books.put(2, new Book(2, "1984", "George Orwell", "2nd", 15));
        books.put(3, new Book(3, "To Kill a Mockingbird", "Harper Lee", "50th Anniversary", 12));
        books.put(4, new Book(4, "The Catcher in the Rye", "J.D. Salinger", "1st",  8));
        books.put(5, new Book(5, "Pride and Prejudice", "Jane Austen", "1st", 20));
        books.put(6, new Book(6, "The Hobbit", "J.R.R. Tolkien", "Collector's", 25));
        books.put(7, new Book(7, "Moby Dick", "Herman Melville", "3rd", 7));
        books.put(8, new Book(8, "Fahrenheit 451", "Ray Bradbury", "1st", 18));
    }

    public void borrowBook(int id,User user){
        if(user.getBookCount() == 5){
            System.out.println("You have already borrowed 5 books");
            return;
        }
        if(books.containsKey(id)){
                if(user.l.contains(id)){
                    System.out.println("You have already bought this book");
                    return;
            }
            Book book = books.get(id);
            book.borrow();
            user.increaseBookCount();
            user.l.add(id);
        }else{
            System.out.println("The book with book Id "+id+" does not exist");
        }
    }

    public void returnBook(int id,User user){
        if(!user.l.contains(id)){
            System.out.println("you are not the borrower of this book");
        }else{
            Book book = books.get(id);
            book.returnBook();
            user.decreaseBookCount();
            user.l.remove(Integer.valueOf(id));
            System.out.println("you have returnes the book successfully");
        }
    }


}
