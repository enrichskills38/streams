package org.streams;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.Map;

public class Collect {
    public static void main() {
//    Collect all even numbers into a new list.
        List<Integer> number2 = Arrays.asList(91, 21, 83, 83, 74, 25, 65, 7, 8, 9, 10);
        List<Integer> evenNumbers = number2.stream().filter(n -> n % 2 == 0).toList();
        System.out.println(evenNumbers);

//    Collect employee names into a Set.
        List<Employee> employees = Arrays.asList(new Employee(12345, "Gayathri", "IT", 10000000, "g@gmail.com"), new Employee(12346, "Arvind", "HR", 190000, "a@gmail.com"), new Employee(12347, "Rahul", "CRM", 194000, "r@gmail.com"));
        Set<String> empNames = employees.stream().map(Employee::getName).collect(Collectors.toSet());
        System.out.println(empNames);
//    Convert a list into a Map of id → name.
        Map<Integer, String> empMap = employees.stream().collect(Collectors.toMap(Employee::getId, Employee::getName));
        System.out.println(empMap);

// Group employees by department.
        Map<String, Long> resDetMap = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

// Count how many employees are in each department.
        Map<String, Long> empDeptMap = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

    }
}
