class Atm  extends Thread{
   private  Sbi a;
    public Atm(Sbi a){
        this.a=a;
    }
    @Override
    public void run(){
        System.out.println("checkbalance ");
        a.checkbalance();

    }
}
class Phonepe extends Thread{
   private  Sbi a;
    public Phonepe(Sbi a){
        this.a=a;
    }
    @Override
    public void run(){
        System.out.println("withdaw");
        a.withdraw(300);

    }

}
class Gpay extends Thread{
   private  Sbi a;
    public Gpay(Sbi a){
        this.a=a;
    }
    @Override
    public void run(){
        System.out.println("deposit");
        a.deposit(788);

    }

}
class Sbi{
    int accountbal;
    
    public Sbi(int accountbal) {
        this.accountbal = accountbal;
    }
     synchronized public void deposit(int deposit){
      accountbal= accountbal+deposit;

    }
    synchronized public void withdraw(int withdwaw){
      accountbal= accountbal-withdwaw;

    }
     synchronized  public void checkbalance(){
      System.out.println("balance is" +accountbal);;

    }

}
public class objectlevellocking {
    public static void main(String[] args) {
        Sbi sb = new Sbi(566);
        Sbi s2= new Sbi(344);
        Atm a= new Atm(sb);
        Gpay g= new Gpay(s2);
        Phonepe p= new Phonepe(s2);
        a.setName("sagar");
        g.setName("alok");
        p.setName("kunal");
        a.start();
        g.start();
        p.start();

        
    }

    
}
