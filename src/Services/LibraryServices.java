package Services;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import Config.DBConfig;
import Entities.Book;
import Entities.User;

public class LibraryServices {
//    public LibraryServices() throws SQLException {
//        HashMap<Integer,Book> initialBooks = new HashMap<>();
//        // Add new Book objects to the 'books' HashMap.
//        // The key is the book's ID, and the value is the Book object itself.
//        initialBooks.put(1, new Book(1, "The Great Gatsby", "F. Scott Fitzgerald", "1st", 10));
//        initialBooks.put(2, new Book(2, "1984", "George Orwell", "2nd", 15));
//        initialBooks.put(3, new Book(3, "To Kill a Mockingbird", "Harper Lee", "50th Anniversary", 12));
//        initialBooks.put(4, new Book(4, "The Catcher in the Rye", "J.D. Salinger", "1st",  8));
//        initialBooks.put(5, new Book(5, "Pride and Prejudice", "Jane Austen", "1st", 20));
//        initialBooks.put(6, new Book(6, "The Hobbit", "J.R.R. Tolkien", "Collector's", 25));
//        initialBooks.put(7, new Book(7, "Moby Dick", "Herman Melville", "3rd", 7));
//        initialBooks.put(8, new Book(8, "Fahrenheit 451", "Ray Bradbury", "1st", 18));
//
//        String sql = "INSERT INTO book VALUES (?,?,?,?,?,?)";
//        try(Connection conn = DBConfig.getConnection();
//                PreparedStatement ps = conn.prepareStatement(sql)){
//            for (Book book : initialBooks.values()) {
//                ps.setInt(1, book.getId());
//                ps.setString(2, book.getAuthor());
//                ps.setString(3, book.getAuthor());
//                ps.setString(4, book.getEdition());
//                ps.setInt(5, book.getTotalQuantity());
//                ps.setInt(6, book.getTotalQuantity());
//                ps.executeUpdate(); // Group multiple inserts for efficiency
//            }
//        }
//    }

    public int getAvailableBooks(int id) throws SQLException {
        String sql = "SELECT availableBooks FROM book where id = ?";
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return rs.getInt("availableBooks");
            }else{
                return  -1;
            }
        }
    }

    public void borrowBook(int id,User user) throws SQLException {
        if(user.getBookCount() == 5){
            System.out.println("You have already borrowed 5 books. You first need to return a book before borrowing another");
            return;
        }
        int availableCopies = getAvailableBooks(id);
        if(availableCopies == -1){
            System.out.println("The book with book Id "+id+" does not exist");
            return;
        }
        if(availableCopies  == 0){
            System.out.println("the book is currently out of stock");
            return;
        }

        if(isBookCurrentlyBorrowed(user.getId(),id)){
            System.out.println("You have already bought this book");
        }else {
            Connection conn = null;
            try {
                conn = DBConfig.getConnection();
                String sql;
                PreparedStatement ps;

                //to decrement the number of books in the book table
                sql = "UPDATE book SET availableBooks = availableBooks+ ? where id = ?";
                ps = conn.prepareStatement(sql);
                ps.setInt(1, -1);
                ps.setInt(2, id);
                ps.executeUpdate();

                //to insert a new row in the record table
                sql = "INSERT INTO record(user_id,book_id,borrow_date, return_date)  VALUES(?,?,?,NULL)";
                ps = conn.prepareStatement(sql);
                ps.setInt(1, user.getId());
                ps.setInt(2, id);
                ps.setDate(3, Date.valueOf(LocalDate.now()));
                ps.executeUpdate();

                //to increment the bookCount for the user
                sql = "UPDATE user SET bookCount  = bookCount +? WHERE id = ?";
                ps = conn.prepareStatement(sql);
                ps.setInt(1, 1);
                ps.setInt(2, user.getId());
                ps.executeUpdate();

                //to increment the bookcount of the object of the user
                user.increaseBookCount();

                System.out.println("here take your book");
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            } finally {
                conn.close();
            }
        }

    }


    public boolean isBookCurrentlyBorrowed( int userId, int bookId) throws SQLException {
        String sql = "SELECT * FROM record WHERE user_id = ? AND book_id = ? AND return_date IS NULL";
        try(Connection conn = DBConfig.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1,userId);
            ps.setInt(2,bookId);
            ResultSet rs  = ps.executeQuery();
            if(rs.next()){
                return true;
            }
            return false;
        }
    }



    public void returnBook(int id,User user) throws SQLException {
        if(!isBookCurrentlyBorrowed(user.getId(), id)){
            System.out.println("you are not the borrower of this book");
        }else{
            Connection conn = null;
            try{
                conn = DBConfig.getConnection();
                String sql;
                PreparedStatement ps;

                //to increment the number of books in the book table
                sql = "UPDATE book SET availableBooks = availableBooks+ ? where id = ?";
                ps = conn.prepareStatement(sql);
                ps.setInt(1,1);
                ps.setInt(2,id);
                ps.executeUpdate();

                //to update the return_date in the record table
                sql = "UPDATE record SET return_date = ?  WHERE user_id = ? AND book_id = ? AND return_date IS NULL";
                ps = conn.prepareStatement(sql);
                ps.setDate(1, Date.valueOf(LocalDate.now()));
                ps.setInt(2,user.getId());
                ps.setInt(3,id);
                ps.executeUpdate();

                //to decrement the bookCount for the user
                sql = "UPDATE user SET bookCount  = bookCount +? WHERE id = ?";
                ps = conn.prepareStatement(sql);
                ps.setInt(1,-1);
                ps.setInt(2,user.getId());
                ps.executeUpdate();

                //to decrement the bookcount of the object of the user
                user.decreaseBookCount();

                System.out.println("Book has been successfully returned");
            }catch (SQLException e){
                System.out.println(e.getMessage());
            }finally {
                conn.close();
            }
        }
    }

    public List<Book> getBooks() throws SQLException {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT * FROM book";
        try(Connection conn = DBConfig.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                list.add(new Book(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("author"),
                        rs.getString("edition"),
                        rs.getInt("totalQuantity")
                ));
            }
        }
        return list;
    }
}
