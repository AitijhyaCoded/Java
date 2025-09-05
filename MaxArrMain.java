
import java.util.Scanner;

class MaxArr {

    int[] arr;
    int val;

    MaxArr() {
    }

    MaxArr(int[] arr) {
        this.arr = arr;
    }

    MaxArr(int val) {
        this.val = val;
    }

    MaxArr find() {
        int max = -100000;
        for (int i : arr) {
            if (i > max) {
                max = i;
            }
        }
        return new MaxArr(max);
    }
}

class SearchArr extends MaxArr {

    int y;

    SearchArr(int y) {
        this.y = y;
    }

    boolean srch(int[] arr1) {
        for (int x : arr1) {
            if (x == y) {
                return true;
            }
        }
        return false;
    }
}

class MaxArrMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        int[] arr1 = new int[n];
        int[] arr2 = new int[n];
        System.out.println("Enter first array:");
        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }
        System.out.println("Enter second array:");
        for (int i = 0; i < n; i++) {
            arr2[i] = sc.nextInt();
        }
        MaxArr m1 = new MaxArr(arr1);
        MaxArr m2 = new MaxArr(arr2);
        int max1 = m1.find().val, max2 = m2.find().val;
        int res = (max1 > max2) ? max1 : max2;
        System.out.print("Maximum is " + res);
        SearchArr obj = new SearchArr(res);
        if (obj.srch(arr1)) {
            System.out.print(" from first array"); 
        }else if (obj.srch(arr2)) {
            System.out.print(" from second array");
        }
    }
}
