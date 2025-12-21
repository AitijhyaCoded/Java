class HiHelloThread implements Runnable {
    String msg;
    public HiHelloThread(String msg) {
        this.msg = msg;
    }
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(msg);
             try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

public class HiHello {
    public static void main(String[] args) {
        Thread hiThread = new Thread(new HiHelloThread("Hi"));
        Thread helloThread = new Thread(new HiHelloThread("Hello"));
        Thread hihelloThread = new Thread(new HiHelloThread("HiHello"));

        hiThread.start();
        helloThread.start();
        hihelloThread.start();
    }
}
