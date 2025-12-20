package demo;
class Thread1 implements Runnable{
        public void run(){
        try {
            for (int i = 1; i <= 10; i++){
                System.out.println(i);
            }
            System.out.println("Thread1 complete!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

class Thread2 implements Runnable{
        public void run(){
        try {
            for (int i = 11; i <= 20; i++){
                System.out.println(i);
            }
            System.out.println("Thread2 complete!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

class Practice3{
    public static void main(String[] args){
        Thread1 obj1 = new Thread1();
        Thread2 obj2 = new Thread2();
        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);
        t1.start(); t2.start();
    }

}
