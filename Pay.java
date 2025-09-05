
class Bank{
    int getROI(){
        return 3;
    }
}

class SBI extends Bank{
    int getROI(){
        return 5;
    }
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
        Bank bb = new Bank();
        b = bb;
        System.out.println("All banks: " + b.getROI());
        SBI bs = new SBI();
        b = bs;
        System.out.println("SBI: " + b.getROI());
        ICICI bi = new ICICI();
        b = bi;
        System.out.println("ICICI: " + b.getROI());
        SBI ba = new SBI();
        b = ba;
        System.out.println("Axis: " + b.getROI());
    }
}
