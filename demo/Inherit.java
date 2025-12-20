package demo;
class Animal {
    void pet(){
        System.out.println("I have a pet");
    }
}
class Dog extends Animal{
    void pet(){
        System.out.println("I have a pet dog");
    }
}
class Cat extends Animal{
    void pet(){
        System.out.println("I have a pet cat");
    }
}

public class Inherit {
    public static void main(String[] args) {
        Animal superOb = new Animal();
        Dog subOb1 = new Dog();
        Cat subOb2 = new Cat();
        superOb.pet();
        subOb1.pet();
        subOb2.pet();
    }
}
