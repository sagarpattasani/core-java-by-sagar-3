
import java.util.Scanner;
class  A extends  Thread{ 
    @Override
    public void run(){
        banking();
    }
    public void banking(){
        int acc=122;
        int bal=12;
        String name="sagar";
        String branch =" kalapathar";
        Scanner sc = new Scanner(System.in);
        System.out.println(" enter  your bank  number  ");
        int x =sc.nextInt();
        System.out.println( " enter your name ");
         String n = sc.next();
         System.out.println( " enter your branch ");
         String u = sc.next();
         if (x==acc &&n.equals(name) &&u.equals(branch) ){
            System.out.println(bal);

         }
         else {
            System.out.println( " bro you enterd wrong data ");
         }

    }
    }
    class B extends  Thread 
    {
        @Override 
         public void run() {
          print();
         }

        public void print(){
            System.out.println(" print start");
            for (int i = 0; i < 10; i++) {
             System.out.println(" ** ");
} }}

public class bank {
    public static void main(String[] args) {
      
      B b = new B();
        A a= new A();
    
      b.start();
        a.start();
        
        
    }
    
}
