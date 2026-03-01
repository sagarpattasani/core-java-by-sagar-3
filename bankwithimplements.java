import java.util.Scanner;
class  C implements  Runnable{ 
    @Override
    public void run(){
     String threadname= Thread.currentThread().getName();
        if ( threadname.equals("bank")){
             banking();
        }
        else{
            print();
        }
    }
   synchronized public void banking(){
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
   synchronized  public void print(){
            System.out.println(" print start");
            for (int i = 0; i < 10; i++) {
                  System.out.println(" ** ");
    }}
    
}

public class bankwithimplements {
    public static void main(String[] args) {
        
        C c = new C();
         Thread a= new Thread(c);
         Thread b = new Thread(c);
         a.setName("bank");
         b.setName("print");
      a.start();
     
       b.start();
          
        
    }
    
}
