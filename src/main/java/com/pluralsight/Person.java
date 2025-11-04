package com.pluralsight;

public class Person implements Comparable<Person>{

    // class attributes
    String lastName;
    String firstName;
    int age;

    // constructor
    public Person (String lastName, String firstName, int age) {

        this.lastName = lastName;
        this.firstName = firstName;
        this.age = age;

    }

    @Override
    public int compareTo(Person p) {

        int last = this.lastName.compareTo(p.lastName);

        int first = this.firstName.compareTo(p.firstName);

        int age = Integer.compare(this.age, p.age);

        return last == 0 ? (first == 0 ? age: first) : last;

    }

}
