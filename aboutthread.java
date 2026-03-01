public class aboutthread extends Thread  {
    public static void main(String[] args) {
        Thread t= new Thread("thread1");
        Thread t2 = new Thread("thread2");
        t.start();
        t2.start();
    ;
    }

@Override
public void run(){
    System.out.println("thread");
        
    }
    
}
