package demo;
import java.util.Scanner;

class Numbers{
    int[] arr;

    public Numbers(int[] arr) {
        this.arr = arr;
    }
    
    void divBy3(){
        int count = 0;
        for (int i : arr) {
            if (i % 3 == 0){
                count += 1;
            }
        }
        System.out.println(count + " elements are divisible by 3");
        System.out.println((arr.length - count) + " elements are not divisible by 3");
    }
}

public class Div3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        System.out.println("Enter array:");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Numbers nums = new Numbers(arr);
        nums.divBy3();
    }
}
