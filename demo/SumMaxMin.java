package demo;
import java.util.Scanner;

class Arr{
    int[] arr; int res;
    public Arr(int[] arr) {
        this.arr = arr;
    }
    public Arr(int res) {
        this.res = res;
    }
    Arr sumLgSm(){
        int max = arr[0], min= arr[0];
        for (int i : arr) {
            if (i > max) max = i;
            if (i < min) min = i;
        }
        int sum = max + min;
        return new Arr(sum);
    }
}

public class SumMaxMin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        System.out.println("Enter array:");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Arr obj = new Arr(arr);
        Arr result = obj.sumLgSm();
        System.out.println("Sum of largest + smallest number is " + result.res);
    }
}
