package demo;
class A {
    synchronized void methodA(B b) {
        System.out.println("Thread 1: Inside A.methodA()");
        try { Thread.sleep(100); } catch (Exception e) {}
        System.out.println("Thread 1: Trying to call B.last()");
        b.last();  // waiting for lock on b <- BLOCKED
    }

    synchronized void last() {
        System.out.println("Inside A.last()");
    }
}

class B {
    synchronized void methodB(A a) {
        System.out.println("Thread 2: Inside B.methodB()");
        try { Thread.sleep(100); } catch (Exception e) {}
        System.out.println("Thread 2: Trying to call A.last()");
        a.last();  // waiting for lock on a <- BLOCKED
    }

    synchronized void last() {
        System.out.println("Inside B.last()");
    }
}

public class Demo {
    public static void main(String[] args) {
        final A a = new A();
        final B b = new B();

        // Thread 1 locks 'a' and tries to lock 'b'
        Thread t1 = new Thread(() -> a.methodA(b));

        // Thread 2 locks 'b' and tries to lock 'a'
        Thread t2 = new Thread(() -> b.methodB(a));

        t1.start();
        t2.start();
    }
}
