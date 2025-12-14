package org.streams;

public class Student {
    private String name;
    private int marks;   // or salary if used in your example (>= 50,000 pass/fail)

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', marks=" + marks + "}";
    }
}
