package demo;

import java.util.Scanner;

class Book{
    String title, author; int price;
    public Book(String title, String author, int price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    Book comparePrice(Book b){
        if (this.price > b.price) return this;
        else return b;
    }
}

public class BookMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter book1 title:");
        String t1 = sc.nextLine();
        System.out.println("Enter book1 author:");
        String a1 = sc.nextLine();
        System.out.println("Enter book1 price:");
        int p1 = sc.nextInt();
        sc.nextLine(); // clear buffer
        Book b1 = new Book(t1, a1, p1);

        System.out.println("Enter book2 title:");
        String t2 = sc.nextLine();
        System.out.println("Enter book2 author:");
        String a2 = sc.nextLine();
        System.out.println("Enter book2 price:");
        int p2 = sc.nextInt();
        Book b2 = new Book(t2, a2, p2);

        Book obj = b1.comparePrice(b2);
        System.out.println("The book with higher price $" + obj.price + " is " + obj.title + " written by " + obj.author);
    }
}
