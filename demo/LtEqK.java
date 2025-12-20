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
    Arr compareK(int k){
        int count = 0;
        for (int i : arr) {
            if (i <= k) count += 1;
        }
        return new Arr(count);
    }
}

public class LtEqK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        System.out.println("Enter array:");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter k:");
        int k = sc.nextInt();
        Arr obj = new Arr(arr);
        Arr result = obj.compareK(k);
        System.out.println(result.res + " numbers are less than or equal to " + k);
    }
}
