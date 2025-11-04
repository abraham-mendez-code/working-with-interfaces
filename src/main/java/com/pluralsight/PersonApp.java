package com.pluralsight;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PersonApp{


    public static void main(String[] args) {

        // build an ArrayList of Person objects
        List<Person> myFamily = new ArrayList<Person>();
        myFamily.add( new Person("Dana", "Wyatt", 63) );
        myFamily.add( new Person("Zachary", "Westly", 31) );
        myFamily.add( new Person("Elisha", "Aslan", 14) );
        myFamily.add( new Person("Ian", "Auston", 16) );
        myFamily.add( new Person("Zephaniah", "Hughes", 9) );
        myFamily.add( new Person("Ezra", "Aiden", 17) );
        myFamily.add( new Person("Ezra", "Jayden", 21));
        myFamily.add( new Person("Ezra", "Aiden", 46));

        String lastName = "Ezra";
        String firstName = "Aiden";
        int age = 46;

        System.out.println("LastName, FirstName | Age");

        Collections.sort(myFamily);
        display(myFamily);

    }

    private static void display(List<Person> result) {
        result.forEach(person -> System.out.printf("%s, %s | %d\n", person.lastName,
                        person.firstName, person.age));
        System.out.println();
    }

}
