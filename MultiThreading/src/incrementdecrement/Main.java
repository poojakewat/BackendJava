package incrementdecrement;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        Value v =new Value();

        Thread t1 = new Thread(new IncrementThread(v));
        Thread t2 = new Thread(new DecrementThread(v));
        t1.start();
        t2.start();
        t1.join();
        t2.join();




        System.out.println("Hello world!");
        System.out.println("final"+v.x);
    }
}