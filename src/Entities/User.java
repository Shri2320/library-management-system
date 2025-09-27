package Entities;

import java.util.ArrayList;

public class User {
    private int id;
    private String fullName;
    private String branch;
    private String contact;
    private String email;
    private int bookCount = 0;
    public ArrayList<Integer> l = new ArrayList<>();
    public User(int id, String fullName, String branch, String contact, String email) {
        this.id = id;
        this.fullName = fullName;
        this.branch = branch;
        this.contact = contact;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return fullName;
    }

    public void setName(String fullName) {
        this.fullName = fullName;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getBookCount() {
        return bookCount;
    }

    public void setBookCount(int bookCount) {
        this.bookCount = bookCount;
    }

    public void increaseBookCount(){
        bookCount++;
    }
    public void decreaseBookCount(){
        bookCount--;
    }

    @Override
    public String toString() {
        return "Id:'" + id + " | " +
                "Name:'" + fullName + " | " +
                "Branch:'" + branch + " | " +
                "Contact:" + contact + " | " +
                "email Id:" + email + " | " +
                "BookCount:" + bookCount;
    }
}