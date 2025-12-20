package demo;
import java.util.Scanner;

class Number{
    int num;

    public Number(int num) {
        this.num = num;
    }
    
    void check(int size){
        int sum = 0, temp = num, dig;
        while (num > 0){
            dig = num % 10;
            sum += Math.pow(dig, size);
            num = num / 10;
        }
        if (sum == temp){
            System.out.println("Armstrong number");
        }
        else{
            System.out.println("Not armstrong number");
        }
    }
}

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number:");
        int num = sc.nextInt();
        Number obj = new Number(num);
        String temp = String.valueOf(num);
        int size = temp.length();
        obj.check(size);
    }
}
