package ua.edu.ucu.apps.orders.mail;

import java.util.concurrent.atomic.AtomicInteger;

public class Client {
    private static final AtomicInteger NEXT_ID = new AtomicInteger(0);

    private final int id;
    private final String name;
    private final int age;
    private final Sex sex;
    private final String email;

    public Client(String name, int age, Sex sex, String email) {
        this.id = NEXT_ID.getAndIncrement();
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Sex getSex() {
        return sex;
    }

    public String getEmail() {
        return email;
    }
}
