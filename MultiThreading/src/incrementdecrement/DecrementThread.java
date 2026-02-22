package incrementdecrement;

public class DecrementThread implements Runnable {

    Value v;

    DecrementThread(Value v){
        this.v=v;
    }
    @Override
    public void run() {
        for(int i=0;i<100000;i++) {
            synchronized(v) {
                v.x--;
            }
            System.out.println("decrement"+v.x);
        }
    }
}
