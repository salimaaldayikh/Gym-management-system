package models;

public class Trainer extends Person {

    private String specialty;

    public Trainer() {

    }

    public Trainer(String specialty, String name, int age, String phone) {

        super(name, age, phone);

        this.specialty = specialty;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public void displayTrainer() {

        System.out.println("Trainer Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phone);
        System.out.println("Specialty: " + specialty);
    }
}
