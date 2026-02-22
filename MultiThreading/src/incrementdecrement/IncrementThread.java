package incrementdecrement;

public class IncrementThread implements Runnable{
    Value v;

    IncrementThread(Value v){
        this.v=v;
    }
    @Override
    public void run() {
        for(int i=0;i<100000;i++) {
            synchronized(v) {
                v.x++;
            }
            System.out.println("increment"+v.x);
        }
    }
}
