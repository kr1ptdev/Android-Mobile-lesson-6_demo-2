package com.example.demo2;

public class Person {
    private final String name;
    private final String speciality;
    private final int age;

    public Person(String name, String speciality, int age) {
        this.name = name;
        this.speciality = speciality;
        this.age = age;
    }

    public String getName() { return name; }
    public String getSpeciality() { return speciality; }
    public int getAge() { return age; }
}