package org.streams;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Filter {
    public static void main(String[] args) {
        //From a list of integers, print only even numbers.
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 9, 8, 7);
        numbers.stream().filter(n->n%2==0).forEach(System.out::println);

        //Print all strings from a list that start with “A” or end with “z”.
        List<Employee> employees = Arrays.asList(
                new Employee(12345,"Gayathri","IT",10000000,"g@gmail.com"),
                new Employee(12346,"Arvind","HR",190000,"a@gmail.com"),
                new Employee(12347,"Rahul","CRM",194000,"r@gmail.com")
        );
        employees.stream().filter(n->n.getName().startsWith("A") || n.getName().endsWith("Z")).forEach(System.out::println);

        //From a list of employees, filter those with salary > 70,000 and from the “IT” department.
        employees.stream().filter(n->n.getSalary()>70000 && n.getDepartment().equals("IT")).forEach(System.out::println);

        //Filter out all null or empty strings from a list.
        List<String> names = Arrays.asList("apple", "", "banana", null, "cherry", "  ", "date", null, "elderberry");
        names.stream().filter(n->n!=null && !n.isBlank()).forEach(System.out::println);

        //Find all words in a sentence longer than 5 characters.
        String str="Artificial intelligence and machine learning are fascinating technologies";
        List<String> strList = Arrays.asList(str.split(" "));
        strList.stream().filter(n->n.length()>5).forEach(System.out::println);
    }
}
