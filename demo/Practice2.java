package demo;
class Practice2 implements Runnable{
    public void run(){
        try {
            for (int i = 10; i>= 1; i--){
                System.out.println(i);
                Thread.sleep(1000);
            }
            System.out.println("Countdown complete!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args){
        Practice2 obj = new Practice2();
        Thread t = new Thread(obj);
        t.start();
    }

}
