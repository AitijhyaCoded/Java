package demo;
import java.util.Scanner;

class Numbers{
    int num1, num2, num3;
    public Numbers(int num1, int num2, int num3) {
        this.num1 = num1;
        this.num2 = num2;
        this.num3 = num3;
    }
    void findEq(){
        if(num1 == num2){
            if (num2 == num3){
                System.out.println("The numbers are equal"); 
                return;
            }
        }
        System.out.println("Not equal");
    }
}

public class Equal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 3 numbers:");
        int n1 = sc.nextInt(); 
        int n2 = sc.nextInt(); 
        int n3 = sc.nextInt();
        Numbers num = new Numbers(n1, n2, n3);
        num.findEq();
    }
}
