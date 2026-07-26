package com.tournament;

/**
 * Administrative staff member who manages tournaments.
 */
public class Organizer extends Person {

    private String department;

    public Organizer(int id, String fullName, int age, String department) {
        super(id, fullName, age);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String getRole() {
        return "Organizer (" + department + ")";
    }
}
