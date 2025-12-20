package demo;
class Person{
    String name; int age;
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void displayDetails(){
        System.out.println("Name: " + name + "\n Age: " + age);
    }
}

class Student extends Person{
    int roll;
    public Student(String name, int age, int roll) {
        super(name, age);
        this.roll = roll;
    }
    void displayDetails(){
        System.out.println("Name: " + name + "\n Age: " + age + "\nRoll: " + roll);
    }
}

class Teacher extends Person{
    String dept;
    public Teacher(String name, int age, String dept) {
        super(name, age);
        this.dept = dept;
    }
    void displayDetails(){
        System.out.println("Name: " + name + "\n Age: " + age + "\nDept: " + dept);
    }
}

public class PersonDetails {
    public static void main(String[] args) {
        Person per = new Person("Pecha", 18);
        Student std = new Student("Khorgosh", 12, 3088);
        Teacher tch = new Teacher("Sheyal", 35, "Hunting");
        per.displayDetails();
        std.displayDetails();
        tch.displayDetails();
    }
}
