package org.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.Map;


public class DepartmentSalary {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(101, "Gayathri", "IT", 100000, "g1@gmail.com"),
                new Employee(102, "Arvind", "HR", 70000, "a@gmail.com"),
                new Employee(103, "Rahul", "CRM", 85000, "r@gmail.com"),
                new Employee(104, "Sameer", "IT", 120000, "s@gmail.com"),
                new Employee(105, "Lavanya", "HR", 95000, "l@gmail.com"),
                new Employee(106, "Jonathan", "CRM", 65000, "j@gmail.com"),
                new Employee(107, "Mahesh", "IT", 150000, "m@gmail.com"),
                new Employee(108, "Sravani", "Finance", 50000, "sr@gmail.com"),
                new Employee(109, "Karthik", "Finance", 75000, "k@gmail.com"),
                new Employee(110, "Christopher", "IT", 110000, "c@gmail.com")
        );
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> list2 = Arrays.asList(4, 5, 6, 7, 8);
        List<Integer> list3 = Arrays.asList(8, 9, 10);
        List<List<Integer>> multipleList = Arrays.asList(list1, list2, list3);

// Words — Used for word frequency
        List<String> words = Arrays.asList(
                "java", "spring", "java", "microservices", "spring", "cloud", "java"
        );

// Student List — Used for partitioning into pass/fail based on salary >= 50k
        List<Student> students = Arrays.asList(
                new Student("Ravi", 45000),
                new Student("Swathi", 65000),
                new Student("John", 80000),
                new Student("Meena", 30000),
                new Student("Vikram", 52000)
        );
        List<Product> products = Arrays.asList(
                new Product(1, "Laptop", 1200),
                new Product(2, "Mobile", 900),
                new Product(3, "Tablet", 400),
                new Product(4, "Smartwatch", 250),
                new Product(5, "Monitor", 700),
                new Product(6, "Keyboard", 150),
                new Product(7, "Headphones", 200)
        );

//        Find top 3 highest-paid employees in each department.
        Map<String, List<Employee>> top3ByDept =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.collectingAndThen(Collectors.toList(),
                                        list -> list.stream()
                                                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                                                .limit(3)
                                                .toList()
                                )
                        ));

//        Find the average salary of each department.
        Map<String, Double> avgSalary = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(avgSalary);

//        Count how many employees have a salary greater than 70,000.
        Map<Employee, Long> resEmp = employees.stream().filter(n -> n.getSalary() > 70000).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(resEmp);

//        Convert a list of integers to a comma-separated string.
        String resStringValue = list1.stream().map(String::valueOf).collect(Collectors.joining(","));
        System.out.println("Converting the List of Integers to Comma separated String" + resStringValue);

//        Return the longest employee name.
        employees.stream().map(Employee::getName).max(Comparator.comparing(String::length)).ifPresent(System.out::println);

//        Partition students into pass and fail lists based on salary >= 50,000.
        Map<Boolean, List<Student>> resStudent = students.stream().collect(Collectors.partitioningBy(n -> n.getMarks() > 50000));
        System.out.println(resStudent);

//        Find the word frequency (word → count).
        Map<String, Long> wordFreq = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(wordFreq);

//        Merge multiple lists of integers into one sorted list without duplicates.
        List<Integer> mulSingleList = multipleList.stream().distinct().flatMap(List::stream).toList();
        System.out.println(mulSingleList);

//        Return top 5 products sorted by price descending.
        products.stream().sorted(Comparator.comparing(Product::getPrice).reversed()).toList().forEach(System.out::println);

//        Find the department with the most employees.
        Map<String, Long> deptWithHighEmp = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        System.out.println(deptWithHighEmp);

//        Find the second highest salary using various approaches.
        employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).skip(1).findFirst().ifPresent(System.out::println);

//        Find the sum of squares of all even numbers.
        list1.stream().filter(n -> n % 2 == 0).map(n -> n * n).reduce(Integer::sum).ifPresent(System.out::println);
    }
}
