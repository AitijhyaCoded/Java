package demo;
import java.util.Scanner;

class Customer {
    String name;
    public Customer(String name) { this.name = name; }
    double getDiscount(double amt) { return amt; } 
}

class RegularCustomer extends Customer {
    public RegularCustomer(String name) { super(name); }
    double getDiscount(double amt) { return amt - amt * 0.05; }
}

class PremiumCustomer extends Customer {
    public PremiumCustomer(String name) { super(name); }
    double getDiscount(double amt) { return amt - amt * 0.20; }
}

class VIPCustomer extends Customer {
    public VIPCustomer(String name) { super(name); }
    double getDiscount(double amt) { return amt - amt * 0.30; } 
}


public class Discount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) { 
            System.out.println("\nEnter type of customer:\n1.ANY\t2.REGULAR\t3.PREMIUM\t4.VIP");
            int ch = sc.nextInt();
            if (ch == 0) { return; } 
            System.out.println("Enter name and amount:");
            String name = sc.next();
            int amount = sc.nextInt();
            Customer c;

            switch (ch) {
                case 1:
                    Customer c1 = new Customer(name);
                    c = c1;
                    System.out.println("Customer: " + c.name + "\nBill amount: " + c.getDiscount(amount));
                    break;
                case 2:
                    RegularCustomer c2 = new RegularCustomer(name);
                    c = c2;
                    System.out.println("Regular Customer: " + c.name + "\nBill amount: " + c.getDiscount(amount));
                    break;
                case 3:
                    PremiumCustomer c3 = new PremiumCustomer(name);
                    c = c3;
                    System.out.println("Premium Customer: " + c.name + "\nBill amount: " + c.getDiscount(amount));
                    break;
                case 4:
                    VIPCustomer c4 = new VIPCustomer(name);
                    c = c4;
                    System.out.println("VIP Customer: " + c.name + "\nBill amount: " + c.getDiscount(amount));
                    break;
                default:
                    System.err.println("Invalid input");
            }
        }
    }
}
