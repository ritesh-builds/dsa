package Heap;

import java.util.Arrays;

class Student implements Comparable<Student> {
    String name;
    int rollNo;
    double cgpa;

    public Student(String name, int rollNo, double cgpa) {
        this.name = name;
        this.rollNo = rollNo;
        this.cgpa = cgpa;
    }

    @Override
    public int compareTo(Student s) {
        return Integer.compare(this.rollNo , s.rollNo);
    }
}
public class CustomComparator {
    public static void main(String[] args) {
        Student s1 = new Student("Angel", 20, 8.1);
        Student s2 = new Student("Sneha", 23, 9.8);
        Student s3 = new Student("Arushi", 40, 7);
        Student s4 = new Student("Anushka", 44, 7.8);
        Student s5 = new Student("Jhanvi", 55, 8.8);

        Student[] arr = {s1, s2, s3, s4, s5};

        Arrays.sort(arr);
        for (Student s: arr){
            System.out.println("Name: "+s.name+", Roll no: "+s.rollNo+", CGPA: "+s.cgpa);
        }
    }
}
