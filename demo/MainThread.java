public class MainThread {
    public static void main(String[] args) {

        Thread t1 = Thread.currentThread();
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Hello");
                t1.sleep(2000);
            }
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}