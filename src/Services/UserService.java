package Services;
import Config.DBConfig;
import Entities.Book;
import Entities.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserService{
    User currUser = null;
    public void register( int id, String fullName,String branch,String contact,String email) throws SQLException {
        String sql = "INSERT INTO user VALUES (?,?,?,?,?,?)";
        try(Connection conn = DBConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1,id);
            ps.setString(2,fullName);
            ps.setString(3,branch);
            ps.setString(4,contact);
            ps.setString(5,email);
            ps.setInt(6,0);
            int rowsAffected = ps.executeUpdate();
            if(rowsAffected == 0){
                System.out.println("User Id already exist. Please enter other User Id");
            }else{

                System.out.println("You have registered successfully");
            }
        }

    }

    public boolean login(int id) throws SQLException {

        String sql = "SELECT * FROM user WHERE id = "+id;
        try(
            Connection conn = DBConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                User user = new User(rs.getInt("id"),rs.getString("fullName"),
                        rs.getString("branch"),rs.getString("contact"),
                        rs.getString("email"));
                currUser = user;
                currUser.setBookCount(rs.getInt("bookCount"));
                System.out.println("Logged in successfully");
                return true;
            }else{
                System.out.println("Invalid user Id. Enter the correct one / You have not registered yet");
                return false;
            }
        }

    }

    public void logout(){
         currUser = null;
        System.out.println("logged Out successfully");
    }
    public boolean isLoggedIn(){
        return currUser!=null;
    }

    public User getCurrUser() {
        return currUser;
    }

    public List<Book> getAllBooks(User user) throws SQLException{
        List<Book> l = new ArrayList<>();
        String sql = "SELECT book_id FROM record WHERE user_id = ? AND return_date IS NULL";
        try(Connection conn = DBConfig.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1,user.getId());
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                int book_id = rs.getInt("book_id");
                String sql1 = "SELECT * FROM book WHERE id = ?";
                PreparedStatement ps1 = conn.prepareStatement(sql1);
                ps1.setInt(1,book_id);
                ResultSet rs1 = ps1.executeQuery();
                while(rs1.next())
                l.add(new Book(
                        rs1.getInt("id"),
                        rs1.getString("name"),
                                rs1.getString("author"),
                                rs1.getString("edition"),
                                rs1.getInt("totalQuantity")
                        )
                        );
            }
            return l;
        }
    }

}
