package demo;
class FirstTen implements Runnable {
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Thread 1: " + i);
        }
    }
}

class NextTen implements Runnable {
    public void run() {
        for (int i = 11; i <= 20; i++) {
            System.out.println("Thread 2: " + i);
        }
    }
}

public class TwoThreadsRunnable {
    public static void main(String[] args) {
        Thread t1 = new Thread(new FirstTen());
        Thread t2 = new Thread(new NextTen());

        t1.start();
        t2.start();
    }
}
