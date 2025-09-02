import java.lang.invoke.StringConcatFactory;
import java.util.Scanner;

public class LibraryManagement {
    private Scanner sc  = new Scanner(System.in);
    private LibraryServices  libraryServices = new LibraryServices();
    private UserService userService = new UserService();
    public static void main(String[] args) {
        new LibraryManagement().start();
    }
    public void start(){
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



    public void register(){
        System.out.println("enter the id taht you want to keep");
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

    public void login(){
        System.out.println("enter your user Id");
        int id = sc.nextInt();

            userService.login(id);

        }



    public void seeAllBooks(){
        for(Book book : libraryServices.books.values()){
            System.out.println(book);
        }
        System.out.println("want to borrow a book?(yes/no)");
        String choice = sc.next();
        if(choice.equalsIgnoreCase("yes")){
            System.out.println("enter the book Id");
            int id = sc.nextInt();
            libraryServices.borrowBook(id,userService.currUser);
        }else{
            System.out.println("Foing back to main menu");
        }
    }

    public void borrowBookk(){
        for(Book book : libraryServices.books.values()){
            System.out.println(book);
        }
        System.out.println("enter the book Id");
        int id = sc.nextInt();
        libraryServices.borrowBook(id,userService.currUser);
    }

    public void returnBookk(){
        System.out.println("enter the id of the book that you wnat to return");
        int id = sc.nextInt();
        libraryServices.returnBook(id,userService.currUser);
    }
    public void logout(){
        System.out.println("Thank you for visiting Shri's Library");
        userService.logout();
    }

    public void seeAllMyBooks(){
        for(Integer id : userService.currUser.l){
            System.out.println(libraryServices.books.get(id));
        }
    }
    public void exit(){
        System.exit(0);
    }

public void showuserMenu(){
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
