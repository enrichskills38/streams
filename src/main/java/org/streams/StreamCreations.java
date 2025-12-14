package org.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamCreations {
    public static void main(String[] args) {
        //Create a stream from a list of integers and print all elements.
        List<Integer> number = Arrays.asList(1, 2, 3, 3, 4, 5);
        number.forEach(System.out::println);

        //Create a stream from an array of strings and print all elements in uppercase.
        String[] chr= {"g","a","y","a","t","h","r","i"};
        Arrays.stream(chr).map(String::toUpperCase).forEach(System.out::println);

        //Create a stream of custom objects (Employee) and print all names.
        List<Employee> employees = Arrays.asList(
                new Employee(12345,"Gayathri","IT",10000000,"g@gmail.com"),
                new Employee(12346,"Arvind","HR",190000,"a@gmail.com"),
                new Employee(12347,"Rahul","CRM",194000,"r@gmail.com")
        );
        employees.forEach(System.out::println);

        //Create an empty stream and handle it gracefully without throwing exceptions.
        Stream<Employee> employeesStream = employees.stream();

        //Generate a stream of numbers from 1 to 10 using Stream.iterate and print them.
        List<Integer> number2 = Arrays.asList(1, 2, 3, 3, 4, 5,6,7,8,9,10);
        Stream<Integer> numberStream=number2.stream();
        System.out.println(numberStream);
    }
}
