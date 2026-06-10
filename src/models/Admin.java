package models;

public class Admin extends Person {

    private String username;

   
    public Admin() {
 /**
 * Represents the system administrator.
 * Inherits from Person.
 * @author Salima
 */
    }

    public Admin(String username, String name, int age, String phone) {

        super(name, age, phone);

        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void displayAdmin() {

        System.out.println("Admin Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phone);
        System.out.println("Username: " + username);
    }
}