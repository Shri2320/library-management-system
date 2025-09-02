import java.util.HashMap;

public class UserService {
    HashMap<Integer,User> users = new HashMap<>();
    User currUser = null;
    public void register( int id, String fullName,String branch,String contact,String email){
        if(users.containsKey(id)){
            System.out.println("User Id already exist. Please enter other User Id");
        }else{
            User user = new User(id, fullName, branch, contact, email);
            users.put(id,user);
            System.out.println("You have registered successfully");
        }
    }

    public boolean login(int id){
        if(users.containsKey(id)){
            User user = users.get(id);
            currUser = user;
            System.out.println("Logged in successfully");
            return true;
        }else{
            System.out.println("Invalid user Id. Enter the correct one");
            return false;
        }
    }

    public void logout(){
         currUser = null;
        System.out.println("logged Out successfully");
    }
    public boolean isLoggedIn(){
        return currUser!=null;
    }
}
