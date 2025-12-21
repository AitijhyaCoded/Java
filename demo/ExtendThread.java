class FirstTen extends Thread {
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Thread 1: " + i);
        }
    }
}

class NextTen extends Thread {
    public void run() {
        for (int i = 11; i <= 20; i++) {
            System.out.println("Thread 2: " + i);
        }
    }
}

public class ExtendThread {
    public static void main(String[] args) {
        FirstTen t1 = new FirstTen(); // change 
        NextTen t2 = new NextTen(); // change

        t1.start();
        t2.start();
    }
}