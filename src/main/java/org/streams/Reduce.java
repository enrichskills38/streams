package org.streams;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Reduce {
    public static void main(String[] args) {
//        Find the sum of all integers in a list.
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 9, 8, 7, 6, 5, 4, 3, 2, 1);
        numbers.stream().reduce(Integer::sum).ifPresent(System.out::println);

//          Find the product of all integers.
        BigInteger product = numbers.stream()
                .map(BigInteger::valueOf)        // convert each int to BigInteger
                .reduce(BigInteger.ONE, BigInteger::multiply);

        System.out.println(product);

//           Find the maximum and minimum number using reduce().
        numbers.stream().max(Comparator.comparing(Integer::intValue)).ifPresent(System.out::println);
        numbers.stream().min(Comparator.comparing(Integer::intValue)).ifPresent(System.out::println);

//           Concatenate all strings in a list with commas.
        List<String> words = Arrays.asList("Java", "Spring", "Hibernate", "Microservices");
        words.stream().reduce(String::concat).ifPresent(System.out::println);
    }
}
