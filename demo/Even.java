package demo;
import java.util.Scanner;

class Numbers{
    int[] arr;
    int val, i;
    String msg = "null";

    public Numbers(int[] arr) {
        this.arr = arr;
    }

    public Numbers(int val, int i) {
        this.val = val;
        this.i = i;
    }

    public Numbers(String msg){
        this.msg = msg;
    }
    
    Numbers evenFirst(){
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0){
                return new Numbers(arr[i], i);
            }
        }
        return new Numbers("Not found");
    }
}

public class Even {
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
        Numbers res = nums.evenFirst();
        if (res.msg.equalsIgnoreCase("not found")){
            System.out.println(res.msg + " as array has odd numbers only");
        } else {
            System.out.println(res.val + " first occurs at position " + (res.i + 1));
        }
    }
}
