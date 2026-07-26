package com.tournament;

/**
 * Abstract base class for any human participant in the system
 * (a player or an organizer). Demonstrates encapsulation:
 * all fields are private and accessed only through getters/setters.
 */
public abstract class Person {

    private int id;
    private String fullName;
    private int age;

    public Person(int id, String fullName, int age) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Every concrete subclass must describe its own role.
     * This is an abstract method - forces overriding in children.
     */
    public abstract String getRole();

    @Override
    public String toString() {
        return "#" + id + " " + fullName + " (" + age + ") - " + getRole();
    }
}
