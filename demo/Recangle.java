package demo;
import java.util.Scanner;

class Dim{
    double l, b, res;
    public Dim(double l, double b) {
        this.l = l;
        this.b = b;
    }
    public Dim(double res) {
        this.res = res;
    }
    Dim peri(){
        return new Dim(2 * (l + b));
    }
    Dim area(){
        return new Dim(l * b);
    }
    Dim diag(){
        return new Dim(Math.sqrt(Math.pow(l, 2) + Math.pow(b, 2)));
    }
}

public class Recangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length and breadth of rectangle:");
        double l = sc.nextDouble(); 
        double b = sc.nextDouble();
        Dim dimensions = new Dim(l, b);
        while(true){
            System.out.println("1.Perimeter\n2.Area\n3.Diagonal\n4.Exit\nChoose:");
            int ch = sc.nextInt();
            switch(ch){
                case 1:
                Dim pr = dimensions.peri();
                System.out.println("Perimeter of rectangle: " + pr.res);
                break;
                case 2:
                Dim ar = dimensions.area();
                System.out.println("Perimeter of rectangle: " + ar.res);
                break;
                case 3:
                Dim dg = dimensions.diag();
                System.out.printf("Diagonal of rectangle: %.3f%n", dg.res);
                break;
                case 4:
                System.out.println("Thank you...");
                return;
                default:
                System.out.println("Invalid input!");
            }
        }
    }
}
