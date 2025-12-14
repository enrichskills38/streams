package org.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class CountMatches {
    public static void main(String[] args) {
//        Count how many numbers are even.
        List<Integer> number2 = Arrays.asList(91, 21, 183, 83, 74, 225, 65, 7, 8, 9, 10);
        Long evenCount = number2.stream().filter(n -> n % 2 == 0).count();
        System.out.println(evenCount);

//        Check if any number is greater than 100.
        boolean numberGreaterThanHundred=number2.stream().anyMatch(n -> n > 100);
        System.out.println(numberGreaterThanHundred);

//        Check if all numbers are positive.
        boolean positiveCheck=number2.stream().allMatch(n -> n > 0);
        System.out.println(positiveCheck);

//        Check if no string is empty.
        boolean noneString=number2.stream().map(String::valueOf).allMatch(String::isEmpty);
        System.out.println(noneString);

//        Find the first element greater than 50.
        number2.stream().filter(n -> n > 50).findFirst().ifPresent(System.out::println);

//        Find any employee working in the IT department.
        List<Employee> employees = Arrays.asList(new Employee(12345, "Gayathri", "IT", 10000000, "g@gmail.com"), new Employee(12346, "Arvind", "HR", 190000, "a@gmail.com"), new Employee(12347, "Rahul", "CRM", 194000, "r@gmail.com"));
        employees.stream().filter(n -> n.getDepartment().equalsIgnoreCase("IT")).findAny().ifPresent(System.out::println);

//        Find the employee with the maximum salary.
        employees.stream().max(Comparator.comparing(Employee::getSalary)).ifPresent(System.out::println);

//          Find the employee with the minimum salary.
        employees.stream().min(Comparator.comparing(Employee::getSalary)).ifPresent(System.out::println);
    }
}
