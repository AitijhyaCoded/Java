package demo;
import java.util.Scanner;

class Numbers{
    int n;
    String msg;
    Numbers(int n){
        this.n = n;
    }
    Numbers(String msg){
        this.msg = msg;
    }
    Numbers find(int n1, int n2, int n3){
        if (n>= n1 && n>=n2 && n>=n3) 
            return new Numbers(n);
        else 
            return new Numbers("Not largest");
    }
}

public class Largest3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers:");
        int num1 = sc.nextInt(), num2 = sc.nextInt(), num3 = sc.nextInt();
        System.out.println("Enter number:");
        int num = sc.nextInt();
        Numbers newN = new Numbers(num);
        Numbers result = newN.find(num1, num2, num3);
        if (result.msg != null)
            System.out.println(result.msg);
        else
            System.out.println("Largest number is: " + result.n);
    }
}
