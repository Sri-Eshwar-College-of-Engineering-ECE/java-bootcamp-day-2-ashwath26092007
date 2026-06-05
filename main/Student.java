package main;

public class Student {

    String name = "Raj";
    int rollNo = 101;

    public void display() {
        String college = "ABC Engineering College";

        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("College: " + college);
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.display();
    }
}
