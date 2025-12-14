package org.streams;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMap {
    public static void main(String[] args) {
        //Flatten a list of lists of integers into a single list.
        List<List<Integer>> lists= Arrays.asList(Arrays.asList(1,2,3,4,5),Arrays.asList(6,7,8,9),Arrays.asList(1,6,3,7));
        List<Integer> lst=lists.stream().flatMap(List::stream).toList();
        System.out.println(lst);

        List<String> sentences = Arrays.asList(
                "The Java Programming is Nice to learn",
               ", it is always fun working with the Java Streams, lambda function and Functional Programming");
        sentences.stream().flatMap(n->Arrays.stream(n.split(" "))).forEach(System.out::println);

        //Flatten a map of departments → list of employees into a single list of employees.
        HashMap<Object, Object> departmentEmployees = new HashMap<>();

        departmentEmployees.put("IT", Arrays.asList(
                new Employee(1, "Alice", "IT", 75000, "alice@company.com"),
                new Employee(2, "Bob", "IT", 72000, "bob@company.com")
        ));

        departmentEmployees.put("HR", Arrays.asList(
                new Employee(3, "Carol", "HR", 68000, "carol@company.com")
        ));

        departmentEmployees.put("Finance", Arrays.asList(
                new Employee(4, "David", "Finance", 80000, "david@company.com"),
                new Employee(5, "Emma", "Finance", 82000, "emma@company.com")
        ));




        //Flatten a list of CSV strings into individual values.

        //Given a list of optional integers, create a flat list of all present integers.
    }
}
