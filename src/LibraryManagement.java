import Entities.Book;
import Entities.User;
import Services.LibraryServices;
import Services.UserService;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class LibraryManagement {
    private Scanner sc  = new Scanner(System.in);
    private LibraryServices libraryServices = new LibraryServices();
//    private LibraryServices libraryServices;
//    {
//        try{
//            libraryServices = new LibraryServices();
//        }catch (SQLException e){
//            System.out.println(e.getMessage());
//        }
//    }
    private UserService userService = new UserService();

    public static void main(String[] args) throws SQLException {
        new LibraryManagement().start();
    }
    public void start() throws SQLException {
        System.out.println("Welcome to Shri's Library");
        while(true){
            if(!userService.isLoggedIn()){
                System.out.println("1.Register");
                System.out.println("2.Login");
                System.out.println("3.Exit");
                int choice = sc.nextInt();
                switch (choice){
                    case 1-> register();
                    case 2-> login();
                    case 3-> exit();
                    default -> System.out.println("Invalid choice");
                }
            }else{
                showuserMenu();
            }

        }
    }

    public void register() throws SQLException {
        System.out.println("enter the id that you want to keep");
        int id  = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter your fullname");
        String name = sc.nextLine();
        System.out.println("Enter your Branch");
        String branch = sc.nextLine();
        System.out.println("Enter your contact number");
        String contact = sc.nextLine();
        System.out.println("Enter your email Id");
        String email = sc.nextLine();
        userService.register(id,name,branch,contact,email);
    }

    public void login() throws SQLException{
        System.out.println("enter your user Id");
        int id = sc.nextInt();

            userService.login(id);

        }



    public void seeAllBooks() throws SQLException{
        for(Book book : libraryServices.getBooks()){
            System.out.println(book);
        }
        System.out.println("want to borrow a book?(yes/no)");
        String choice = sc.next();
        if(choice.equalsIgnoreCase("yes")){
            System.out.println("enter the book Id");
            int id = sc.nextInt();
            libraryServices.borrowBook(id,userService.getCurrUser());
        }else{
            System.out.println("Going back to main menu");
        }
    }

    public void borrowBookk() throws SQLException {
        for(Book book : libraryServices.getBooks()){
            System.out.println(book);
        }
        System.out.println("enter the book Id");
        int id = sc.nextInt();
        libraryServices.borrowBook(id,userService.getCurrUser());
    }

    public void returnBookk() throws SQLException {
        System.out.println("enter the id of the book that you wnat to return");
        int id = sc.nextInt();
        libraryServices.returnBook(id,userService.getCurrUser());
    }
    public void logout(){
        System.out.println("Thank you for visiting Shri's Library");
        userService.logout();
    }

    public void seeAllMyBooks() throws SQLException {
        List<Book> list = userService.getAllBooks(userService.getCurrUser());
        for(Book b:list){
            System.out.println(b);
        }
    }
    public void exit(){
        System.exit(0);
    }

public void showuserMenu() throws SQLException {
    while(true){
        if(userService.isLoggedIn()){
            System.out.println("1.to See all books");
            System.out.println("2.Borrow a book");
            System.out.println("3.Return a book");
            System.out.println("4.See all my books");
            System.out.println("5.Logout");
            int choice = sc.nextInt();
            switch (choice){
                case 1-> seeAllBooks();
                case 2-> borrowBookk();
                case 3-> returnBookk();
                case 4-> seeAllMyBooks();
                case 5->logout();

                default -> System.out.println("Invalid choice");
            }
        }else{
            new LibraryManagement().start();
        }
    }}

}
