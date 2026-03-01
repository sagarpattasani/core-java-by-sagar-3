class  Mycar implements Runnable{

    @Override
    public void run() {
        try {
            System.out.println(Thread.currentThread().getName() +" has parked car");
            Thread.sleep(3000);
        
            System.out.println(Thread.currentThread().getName()+" has enterd car");
               Thread.sleep(3000);
            
            System.out.println(Thread.currentThread().getName()+ " has come back the car");
               Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

public class cars {
    public static void main(String[] args) {
        Mycar car= new Mycar();
      Thread t= new Thread(car);
     Thread t2= new Thread(car);
     Thread t3= new Thread(car);
     t.setName("sagar");
     t2.setName("alok");
     t3.setName("kunal");
     t.start();
     t2.start();
     t3.start();

        
    }
    
}
