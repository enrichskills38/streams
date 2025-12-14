package org.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.Map;

public class IndexProblems {
    public static void main(String[] args) {
//        Get the element at a specific index from a list using streams
//        Input: List → [10, 20, 30, 40, 50], Index → 2
          List<Integer> lst= Arrays.asList(10,20,30,40,50);
          IntStream.range(0,lst.size()).filter(i->i==2).map(lst::get).forEach(System.out::println);

//        Find the index of the first element that matches a given condition using streams
//        Input: List → [5, 12, 7, 20, 3], Condition → “find first number > 10”
          List<Integer> lst2=Arrays.asList(5, 10, 7, 20, 3);
          IntStream.range(0,lst2.size()).sorted().filter(i->lst2.get(i)>10).findFirst().ifPresent(System.out::println);

//        Convert a list into a Map of index → element
//        Input: List → ["apple", "banana", "kiwi", "grape"]
          List<String> lst3=Arrays.asList("apple", "banana", "kiwi", "grape");
          Map<Integer, String> lst3Map=IntStream.range(0,lst3.size()).boxed().collect(Collectors.toMap(i->i, lst3::get));
          System.out.println(lst3Map);

//        Convert a list into a Map of element → index
//        Input: List → ["A", "B", "C", "D"]
          List<String> lst4=Arrays.asList("A", "B", "C", "D");
          Map<String, Integer> lst4Map=IntStream.range(0,lst4.size()).boxed().collect(Collectors.toMap(lst4::get,i->i));
          System.out.println(lst4Map);

//        Find the index of the maximum element using streams
//        Input: List → [15, 80, 22, 50, 9]
          List<Integer> lst5=Arrays.asList(15, 00, 22, 50, 9);
          IntStream.range(0,lst5.size()).boxed().max(Comparator.comparing(lst5::get)).ifPresent(System.out::println);

//        Find the index of the minimum element using streams
//        Input: List → [15, 80, 22, 50, 9]
          List<Integer> lst6=Arrays.asList(15, 00, 22, 50, 9);
          IntStream.range(0,lst6.size()).boxed().min(Comparator.comparing(lst6::get)).ifPresent(System.out::println);

//        Get the last element of a list using streams
//        Input: List → [100, 200, 300, 400]
          List<Integer> lst7=Arrays.asList(100, 200, 300, 400);
          lst7.stream().skip(lst7.size()-1).findFirst().ifPresent(System.out::println);

//        Get the top N elements with their index positions using streams
//        Input: List → [9, 3, 15, 7, 22, 1], N → 3
          List<Integer> lst8=Arrays.asList(9, 3, 15, 7, 22, 1);
          IntStream.range(0,lst8.size()).boxed().sorted((i,j)->lst8.get(j)-lst8.get(i)).limit(3).forEach(System.out::println);

//        Return a sublist between two indexes using streams
//        Input: List → [10, 20, 30, 40, 50, 60], Start → 2, End → 4

//        Partition list items by even index and odd index
//        Input: List → ["a", "b", "c", "d", "e", "f"]
          List<String> lst10=Arrays.asList("a", "b", "c", "d", "e", "f");
          Map<Boolean,List<Integer>> lst10OddEven=IntStream.range(0,lst10.size()).boxed().collect(Collectors.partitioningBy(n->n%2==0));
          System.out.println(lst10OddEven);

          //to get the values instead of index:
          Map<Boolean,List<String>> lst10ValuesOddEven=IntStream.range(0,lst10.size()).boxed()
                  .collect(Collectors.partitioningBy(n->n%2==0,Collectors.mapping(lst10::get,Collectors.toList())));
          System.out.println(lst10ValuesOddEven);

//        Check if the element at index N satisfies a condition using streams
//        Input: List → [4, 9, 12, 7], Index → 2, Condition → “is divisible by 3”
          List<Integer> lst11=Arrays.asList(4, 9, 12, 7);
          int N=2;
          IntStream.range(0,lst11.size()).filter(i->i==N && lst11.get(i)%3==0).findFirst().ifPresent(System.out::println);

//        Pair each element with its index (index-value pairs) using streams
//        Input: List → ["red", "blue", "green"]
          List<String> lst12=Arrays.asList("red", "blue", "green");
          Map<String,Integer> lst12MapValues=IntStream.range(0,lst12.size()).boxed().collect(Collectors.toMap(lst12::get,i->1));
          System.out.println(lst12MapValues);

//        Find the index of the first repeating element using streams
//        Input: List → [3, 5, 2, 5, 7, 3]

//        Find the index of each character in a string using streams
//        Input: String → "program"

//        Count how many elements appear at even indexes
//        Input: List → [11, 22, 33, 44, 55, 66]
          List<Integer> lst15=Arrays.asList(11, 22, 33, 44, 55, 66);
          Long evenIndexElementsCount=IntStream.range(0,lst15.size()).boxed().filter(i->i%2==0).count();
          System.out.println(evenIndexElementsCount);

//        Count how many elements appear at odd indexes
//        Input: List → [11, 22, 33, 44, 55, 66]
          List<Integer> lst16=Arrays.asList(11, 22, 33, 44, 55, 66);
          Long oddIndexElementsCount=IntStream.range(0,lst16.size()).boxed().filter(i->i%2!=0).count();
          System.out.println(oddIndexElementsCount);


    }
}
