package demo;
import java.util.Scanner;

class Series{
    int n;
    public Series(int n) {
        this.n = n;
    }
    Series calSum(){
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            int temp = 0;
            for (int j = i; j <= (2*i - 1); j++) {
                temp += j;
            }
            sum += temp;
        }
        return new Series(sum);
    }
}

public class SeriesSum1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        Series ser = new Series(n);
        Series sum = ser.calSum();
        System.out.println("Sum is " + sum.n);
    }
}
