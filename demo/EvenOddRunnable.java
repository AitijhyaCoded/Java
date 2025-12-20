package demo;
class EvenRunnable implements Runnable {
    public void run() {
        for (int i = 2; i <= 20; i += 2) {
            System.out.println("Even: " + i);
        }
    }
}

class OddRunnable implements Runnable {
    public void run() {
        for (int i = 1; i <= 20; i += 2) {
            System.out.println("Odd: " + i);
        }
    }
}

public class EvenOddRunnable {
    public static void main(String[] args) {
        Thread even = new Thread(new EvenRunnable());
        Thread odd = new Thread(new OddRunnable());

        even.start();
        odd.start();
    }
}
