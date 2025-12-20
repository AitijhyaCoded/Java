package demo;
import java.util.Scanner;

class Series{
    int n;

    public Series(int n) {
        this.n = n;
    }
    
    void generate(){
        System.out.println("\nSeries:");
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
    }
}

class PrimeSeries extends Series{
    
    public PrimeSeries(int n) {
        super(n);
    }

    boolean isPrime(int num){
        if (num <= 1) return false;
        if (num == 2) return true;
        if (num % 2 == 0) return false;
        for (int i = 3; i < Math.sqrt(num); i++) {
            if( num % i == 0) return false;
        }
        return true;
    }
    
    void generate(){
        System.out.println("\nPrime Series:");

        for (int i = 1; i <= n; i++) {
            if(isPrime(i)){
                System.out.print(i + " ");
            }
        }
    }
}

class FiboSeries extends Series{
    
    public FiboSeries(int n) {
        super(n);
    }
    
    void generate(){
        System.out.println("\nFibonacci Series:");
        int a = 0, b = 1, c = 1;
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            a = b; b = c; c = a + b;
        }
    }
}

class SqSeries extends Series{
    
    public SqSeries(int n) {
        super(n);
    }
    
    void generate(){
        System.out.println("\nSquare Series:");

        for (int i = 1; i <= n; i++) {
            System.out.print(Math.pow(i, 2) + " ");
        }
    }
}

public class DiffSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        Series s; // reference
        Series ns = new Series(n);
        s = ns;
        s.generate();
        PrimeSeries ps = new PrimeSeries(n);
        s = ps;
        s.generate();
        FiboSeries fs = new FiboSeries(n);
        s = fs;
        s.generate();
        SqSeries ss = new SqSeries(n);
        s = ss;
        s.generate();
    }
}
