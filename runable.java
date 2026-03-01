public class runable implements Runnable {
    public static void main(String[] args) {
    
        Thread t= new Thread(new runable());
        t.start();
        Runnable r=()->System.out.println("task of thrad");
        Thread t2= new Thread(r);
        t2.start();
        
    }

    @Override
    public void run() {
     System.out.println("threads");
    }
    
}
