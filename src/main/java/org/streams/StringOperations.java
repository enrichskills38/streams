package org.streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.Map;

public class StringOperations {
    public static void main(String[] args){
        String str="PrograMMing123!!apple BANANA racecar";
        //Remove duplicate characters from a string.
          String resStr=str.chars().mapToObj(ch->String.valueOf((char)ch)).map(String::toLowerCase).distinct().collect(Collectors.joining());
          System.out.println(resStr);

        //Count frequency of each character in a string.
        Map<Character, Long> charCount=str.chars().map(Character::toLowerCase).mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(charCount);

        //Find first non - repeated character in a string.
        str.chars().mapToObj(ch->(char)ch).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().filter(n->n.getValue() > 0).findFirst().ifPresent(System.out::println);

        //Find all repeated characters in a string.
        str.chars().mapToObj(n->String.valueOf((char)n)).map(String::toLowerCase)
                .collect(Collectors.groupingBy(n->n.charAt(0),Collectors.counting()))
                .entrySet().stream().filter(n->n.getValue()>0).forEach(System.out::println);

        //Check if a string has all unique characters.
        Boolean uniqueCharacterString=str.chars().distinct().count()==str.length();
        System.out.println(uniqueCharacterString);

        //Reverse a string using streams.
        String reverseString= Arrays.asList(str.split("")).stream()
                .collect(Collectors.collectingAndThen(Collectors.toList(), lst->{
                    Collections.reverse(lst);
                    return lst.stream()
                            .map(String::valueOf)
                            .collect(Collectors.joining());}));
        System.out.println(reverseString);

        //Convert uppercase letters to lowercase and vice versa using streams.
       String lowerCaseString= str.chars().mapToObj(n->String.valueOf((char)n)).map(String::toLowerCase).collect(Collectors.joining());
       System.out.println(lowerCaseString);
       String upperCaseString=lowerCaseString.toUpperCase();
       System.out.println(upperCaseString);

        //Remove all vowels from a string.
        String removedVowels=str.chars().mapToObj(n->String.valueOf((char)n)).filter(n->!"aeiou".contains(n)).collect(Collectors.joining());
        System.out.println(removedVowels);

        //Check if a string is a palindrome.
        String palin="Gayathri";
        List<String> names = Arrays.asList("Alice", "Bob", "Andrew", "Charlie", "David", "Angela", "bob", "Zara", "");
        boolean palindromeCheck=palin.equalsIgnoreCase(new StringBuilder(palin).reverse().toString());
        System.out.println(palindromeCheck);
        Map<Boolean, List<String>> palindromeChck=names.stream().collect(Collectors.groupingBy(n-> !n.isEmpty() && n.equalsIgnoreCase(new StringBuilder(n).reverse().toString())));
        System.out.println(palindromeChck);

        //Check if two strings are anagrams.
        String str1 = "listen";
        String str2 = "silent";
        boolean anagram= Arrays.equals(str1.chars().sorted().toArray(), str2.chars().sorted().toArray());
        System.out.println(anagram);

        //GroupLayout.Group a list of anagrams.
        //Input: ["eat", "tea", "tan", "ate", "nat", "bat"]
        List<String> anagramCheck=Arrays.asList("eat","tea","tan","ate","nat","bat");
        Map<String, List<String>> anagramCheckRes=anagramCheck.stream().collect(Collectors.groupingBy(n->n.chars().sorted().mapToObj(c->String.valueOf((char)c)).collect(Collectors.joining())));
        System.out.println(anagramCheckRes);

        //Partition words into anagrams and non - anagrams.
        Map<Boolean,List<String>> anagramGrp=anagramCheck.stream()
                .collect(Collectors.partitioningBy(word -> anagramCheck.stream()
                        .anyMatch(other->!other.equalsIgnoreCase(word) && Arrays.equals(word.chars().sorted().toArray(),other.chars().sorted().toArray()))));
        System.out.println(anagramGrp);

        //Find the most frequent character in a string.
        String str4="Gayathri";
        str4.chars().mapToObj(c->String.valueOf((char)c)).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue()).ifPresent(System.out::println);

        //Find characters appearing more than once.
        str4.chars().mapToObj(c->String.valueOf((char)c)).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(n->n.getValue()>1).findFirst().ifPresent(System.out::println);

        //Count number of vowels and consonants in a string.
        Map<Boolean, List<String>> vcString=str4.chars().mapToObj(c->String.valueOf((char)c)).collect(Collectors.partitioningBy(n->"aeiou".contains((CharSequence) n)));
        System.out.println(vcString);

        //Count uppercase, lowercase, digits, and special characters.
        Map<String, Long> result =
                str.chars()
                        .mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(ch -> {
                            if (Character.isUpperCase(ch)) return "UPPERCASE";
                            else if (Character.isLowerCase(ch)) return "LOWERCASE";
                            else if (Character.isDigit(ch)) return "DIGIT";
                            else return "SPECIAL";
                        }, Collectors.counting()));
        System.out.println(result);

        //Get distinct characters sorted alphabetically.
        str4.chars().mapToObj(n->(char)n).sorted().distinct().forEach(System.out::println);


        //Palindrome
        //Single String
        String strValue="madam";
        strValue.equals(strValue.chars().mapToObj(b->(String.valueOf((char)b)))
                .collect(Collectors.collectingAndThen(Collectors.toList(),lst->{
                    Collections.reverse(lst);
                    return lst.stream().map(String::valueOf).collect(Collectors.joining(""));
                })));
        //list of string for Palindrome
        List<String> words = Arrays.asList("madam", "racecar", "hello", "level", "world");
        Map<Boolean,Long> palindromeCount=words.stream().collect(Collectors.groupingBy(n->!n.isEmpty() && n.equalsIgnoreCase(new StringBuilder(n).reverse().toString()), Collectors.counting()));
        System.out.println(palindromeCount);

        //Anagram
        //checking two string are anagram or not
        String s1="listen";
        String s2="silent";
        Boolean anagramRes=Arrays.equals(s1.chars().sorted().toArray(), s2.chars().sorted().toArray());
        System.out.println(anagramRes);

        //multiple Anagram
        List<String> anagramCheck1=Arrays.asList("eat","tea","tan","ate","nat","bat");
        Map<String, List<String>> angrmRes=anagramCheck1.stream().collect(Collectors.groupingBy(n->n.chars().sorted().mapToObj(c->String.valueOf((char)c)).collect(Collectors.joining())));
        System.out.println(angrmRes);

        //Grouping anagram or non grouping
        Map<Boolean,List<String>> angrmREs=anagramCheck1.stream()
                .collect(Collectors.partitioningBy(word->anagramCheck1.stream()
                        .anyMatch(other->!other.equals(word) &&
                                Arrays.equals(word.chars().sorted().toArray(),other.chars().sorted().toArray()))));
        System.out.println(angrmREs);


    }
}
