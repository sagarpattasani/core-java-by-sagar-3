class Atm  extends Thread{
    @Override
    public void run(){
        System.out.println("checkbalance ");
        Sbi.checkbalance();

    }
}
class Phonepe extends Thread{
    @Override
    public void run(){
        System.out.println("withdaw");
        Sbi.withdraw(300);
    }}
class Gpay extends Thread{
    @Override
    public void run(){
        System.out.println("deposit");
        Sbi.deposit(788);
}
}
class Sbi{
    static int accountbal;
    
    public Sbi(int accountbal) {
        this.accountbal = accountbal;
    }
     synchronized public static  void deposit(int deposit){
      accountbal= accountbal+deposit;

    }
    synchronized public static void withdraw(int withdwaw){
      accountbal= accountbal-withdwaw;

    }
     synchronized  public static  void checkbalance(){
      System.out.println("balance is" +accountbal);;

    }

}
public class classlevellocking {
    public static void main(String[] args) {
        Sbi sb = new Sbi(667);
        Sbi s2= new Sbi(344);
        Atm a= new Atm();
        Gpay g= new Gpay();
        Phonepe p= new Phonepe();
        a.setName("sagar");
        g.setName("alok");
        p.setName("kunal");
        a.start();
        g.start();
        p.start();
    }

    
}
