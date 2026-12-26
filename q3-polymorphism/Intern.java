/*
 * Name: [AMOAH NICHOLAS]
 * Student ID: [22489222]
 * Question 3: Polymorphism
 */

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.0);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}