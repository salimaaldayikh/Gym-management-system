
package models;


/**
 * Represents a gym member.
 * Inherits from Person.
 * @author Salima
 */
public class Member extends Person  {

    private int memberId;

    public Member() {

    }

    public Member(int memberId, String name, int age, String phone) {

     
        super(name, age, phone);

        this.memberId = memberId;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public void displayMember() {

        System.out.println("Member ID: " + memberId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phone);
    }
}
