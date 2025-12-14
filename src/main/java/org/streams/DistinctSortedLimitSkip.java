package org.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

public class DistinctSortedLimitSkip {
    public static void main(String[] args) {
//    Remove duplicates from a list using distinct().
        List<Integer> number2 = Arrays.asList(91, 21, 83, 83, 74, 25, 65, 7, 8, 9, 10);
        List<Integer> resNum=number2.stream().distinct().toList();
        System.out.println(resNum);

//    Sort a list of integers in ascending order.
        List<Integer> lstAsscendingValues=number2.stream().sorted(Comparator.comparing(Function.identity())).toList();
        System.out.println(lstAsscendingValues);

//    Sort employees by name and then by salary.
        List<Employee> employees = Arrays.asList(
                new Employee(12345,"Gayathri","IT",10000000,"g@gmail.com"),
                new Employee(12346,"Arvind","HR",190000,"a@gmail.com"),
                new Employee(12347,"Rahul","CRM",194000,"r@gmail.com")
        );
        employees.stream().sorted(Comparator.comparing(Employee::getName).thenComparing(Employee::getSalary)).forEach(System.out::println);

//    Get the first 3 highest-paid employees.
        employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).limit(3).forEach(System.out::println);

//    Skip the first 2 elements and return the rest.
employees.stream().skip(2).forEach(System.out::println);
//    Find the second-largest number using sorted(), skip(), and findFirst().
        employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).skip(1).findFirst().ifPresent(System.out::println);
    }
}
