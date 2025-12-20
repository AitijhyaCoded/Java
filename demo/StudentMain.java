package demo;
import java.util.Scanner;

class Student{
    String name; int m1, m2, m3;

    public Student(String name, int m1, int m2, int m3) {
        this.name = name;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }
    
    double calAvg(){
        return (m1 + m2 + m3) / 3;
    }

    Student compare(Student s){
        return (this.calAvg() > s.calAvg() ? this : s);
    }

}

public class StudentMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s1 = new Student("Pecha", 80, 70, 65);
        Student s2 = new Student("Beral", 40, 90, 95);
        Student avg = s1.compare(s2);
        System.out.println("Student " + avg.name + " have higher average of " + avg.calAvg());
    }
}
