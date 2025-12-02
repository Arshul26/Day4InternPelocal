package com.streampractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

class Employee {
    String name;
    int salary;

    public Employee(String name, int salary){
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " (" + salary + ")";
    }
}


public class StreamQuestions {
    public static void main(String[] args) {

        List<Integer> nums = List.of(1,2,3,4,5,6);

        //Printing even numbers
        nums.stream()
                .filter(n -> n%2==0)
                .forEach(System.out::println);

        //Creating a new list with squares of numbers
        List<Integer> newlist = nums.stream()
                .map(n -> n*n)
                .toList();
        System.out.println(newlist);

        List<String> names = new ArrayList<>(Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve"));
        //Filtering names starting with 'A'
        names.stream()
                .filter(n -> n.startsWith("A"))
                .forEach(System.out::println);

        //Count how many names have length > 5
        names.stream()
                .filter(n -> n.length() > 5)
                .forEach(System.out::println);

        //Convert all names to uppercase
        names.stream()
                .map(n -> n.toUpperCase())
                .forEach(System.out::println);

        //Sort a list of integers in descending order
        List<Integer> sortedList = nums.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println(sortedList);

        //Find the maximum number from the list
        int maxNum = nums.stream()
                .max(Integer::compareTo)
                .orElseThrow();
        System.out.println("Maximum number: " + maxNum);

        //Find the minimum number from the list
        int minNum = nums.stream()
                .min(Integer::compareTo)
                .orElseThrow();
        System.out.println("Minimum number: " + minNum);

        //Sum all numbers in a list using reduce()
        int sum = nums.stream()
                .reduce(0, (a, b) -> a + b);
        System.out.println("Sum of all numbers: " + sum);

        //Combine two lists into one
        List<Integer> randomList = new ArrayList<>(Arrays.asList(7,8,9));
        List<Integer> combinedList = Stream.concat(nums.stream(), randomList.stream())
                .toList();
        System.out.println("Combined List: " + combinedList);

        //Remove duplicate elements from a list
        List<Integer> listWithDuplicates = new ArrayList<>(Arrays.asList(1,2,2,3,4,4,5));
        List<Integer> distinctList = listWithDuplicates.stream()
                .distinct()
                .toList();
        System.out.println("Distinct List: " + distinctList);

        //Get only unique words from a list of strings
        List<String> wordsWithDuplicates = new ArrayList<>(Arrays.asList("apple", "banana", "apple", "orange", "banana"));
        List<String> uniqueWords = wordsWithDuplicates.stream()
                .distinct()
                .toList();
        System.out.println("Unique Words: " + uniqueWords);

        //Find first element from a list using stream
        int firstElement = nums.stream()
                .findFirst()
                .orElseThrow();
        System.out.println("First Element: " + firstElement);

        //Check if a list contains any number > 50
        boolean hasGreaterThan50 = nums.stream()
                .anyMatch(n -> n > 50);
        System.out.println("Contains number greater than 50: " + hasGreaterThan50);

        //Check if all numbers are even
        boolean allEven = nums.stream()
                .allMatch(n -> n % 2 == 0);
        System.out.println("All numbers are even: " + allEven);

        Employee emp1 = new Employee("John", 50000);
        //emp1.name = "John";
        //emp1.salary = 50000;
        Employee emp2 = new Employee("Jane", 60000);
        //emp2.name = "Jane";
        //emp2.salary = 60000;
        Employee emp3 = new Employee("Doe", 55000);
        //emp3.name = "Doe";
        //emp3.salary = 55000;

        //Filter employees with salary > 50,000
        List<Employee> employees = new ArrayList<>(Arrays.asList(emp1, emp2, emp3));
        List<Employee> highEarners = employees.stream()
                .filter(e -> e.salary > 50000)
                .toList();
        System.out.println("Employees with salary > 50,000: " + highEarners.size());

        //Find the employee with highest salary
        Employee highestPaid = employees.stream()
                .max(Comparator.comparingInt(e -> e.salary))
                .orElseThrow();
        System.out.println("Highest Paid Employee: " + highestPaid.name);

        //Convert List<Employee> to List<String> of employee names
        List<String> employeeNames = employees.stream()
                .map(e -> e.name)
                .toList();
        System.out.println("Employee Names: " + employeeNames);

        //Sort employees by salary
        List<Employee> sortedEmployees = employees.stream()
                .sorted(Comparator.comparingInt(e -> e.salary))
                .toList();
        System.out.println("Employees sorted by salary:");
        sortedEmployees.forEach(e -> System.out.println(e.name + ": " + e.salary));

        //Convert a list of words into a single string
        List<String> words = new ArrayList<>(Arrays.asList("Java", "is", "fun"));
        String sentence = words.stream()
                .reduce("", (a, b) -> a + " " + b).trim();
        System.out.println("Sentence: " + sentence);
    }
}
