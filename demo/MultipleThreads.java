class FirstTen implements Runnable {
    String name;

    public FirstTen(String name) {
        this.name = name;
    }
    
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Thread " + name + ": " + i);
        }
    }
}


public class MultipleThreads {
    public static void main(String[] args) {
        Thread t1 = new Thread(new FirstTen("First"));
        Thread t2 = new Thread(new FirstTen("Second"));

        t1.start();
        t2.start();
    }
}
