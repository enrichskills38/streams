package org.streams;

import java.util.Arrays;
import java.util.List;

public class Map {
    public static void main(String[] args) {
        //Convert all names in a list to uppercase.
        List<Employee> employees = Arrays.asList(
                new Employee(12345,"Gayathri","IT",10000000,"g@gmail.com"),
                new Employee(12346,"Arvind","HR",190000,"a@gmail.com"),
                new Employee(12347,"Rahul","CRM",194000,"r@gmail.com")
        );
        employees.stream().map(n->n.getName().toUpperCase()).forEach(System.out::println);

        //From a list of integers, return a list of their squares.
        List<Integer> numbers=Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 9, 8, 7, 6, 5, 4, 3, 2, 1);
        numbers.stream().distinct().sorted().map(n->n*n).forEach(System.out::println);

        //Extract only email IDs from a list of Employee objects.
        employees.stream().map(Employee::getEmail).forEach(System.out::println);

        //Convert a list of strings into their lengths.
        List<String> names = Arrays.asList("apple", "", "banana", null, "cherry", "  ", "date", null, "elderberry");
        names.stream().filter(n->n!=null && n!="").map(String::length).forEach(System.out::println);

        //From a list of sentences, return a list of all words in lowercase.
        List<String> sentences = Arrays.asList(
                "Hello World",
                "Java STREAM Practice",
                "I Love Coding"
        );
        sentences.stream().map(String::toLowerCase).forEach(System.out::println);

    }

}
