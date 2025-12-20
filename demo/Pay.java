package demo;

abstract class Bank{
    abstract int getROI();
}

class ICICI extends Bank{
    int getROI(){
        return 6;
    }
}

class Axis extends Bank{
    int getROI(){
        return 7;
    }
}

public class Pay {
    public static void main(String[] args) {
        Bank b;
        SBI bs = new SBI();
        b = bs;
        System.out.println("SBI: " + b.getROI());
        ICICI bi = new ICICI();
        b = bi;
        System.out.println("ICICI: " + b.getROI());
        Axis ba = new Axis();
        b = ba;
        System.out.println("Axis: " + b.getROI());
    }
}
