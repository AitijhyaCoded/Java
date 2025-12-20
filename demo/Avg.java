package demo;
import java.util.Scanner;

class Arr{
    int[] arr; int avg1, avg2;
    public Arr(int[] arr) {
        this.arr = arr;
    }

    public Arr(int avg1, int avg2) {
        this.avg1 = avg1;
        this.avg2 = avg2;
    }
    
    int findAvg(){
        int sum = 0;
        for (int i : arr) {
            sum += i;
        }
        return sum/arr.length;
    }
}

class LargeAvg extends Arr{

    public LargeAvg(int avg1, int avg2) {
        super(avg1, avg2);
    }
    
    int largerAvg(){
        return (avg1 > avg2 ? avg1 : avg2);
    }
}

public class Avg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        System.out.println("Enter first array:");
        int[] arr1 = new int[n];
        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }
        System.out.println("Enter second array:");
        int[] arr2 = new int[n];
        for (int i = 0; i < n; i++) {
            arr2[i] = sc.nextInt();
        }
        Arr obj1 = new Arr(arr1);
        Arr obj2 = new Arr(arr2);
        int av1 = obj1.findAvg();
        int av2 = obj2.findAvg();
        LargeAvg subObj = new LargeAvg(av1, av2);
        int res = subObj.largerAvg();
        System.out.println("Larger average is " + res);
    }
}
