
package models;
/**
 * Represents a person in the gym management system.
 * Stores basic information such as name, age and phone.
 * @author Salima
 */
public abstract class Person {

    protected String name;
    protected int age;
    protected String phone;

    public Person() {

    }

    public Person(String name, int age, String phone) {
        this.name = name;
        this.age = age;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
