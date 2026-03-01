class A implements Runnable{
    // String Book1= new String(" java");
    // String Book2=new String(" python");
    // String Book3=new String(" c");
    String Book1=  "java";
    String Book2= " python";
    String Book3=" c";
    @Override
    public void run() {
         String threadname= Thread.currentThread().getName();
        if (threadname.equals("sagar")){
         
            try{
                System.out.println("student1 enter" );
                 Thread.sleep(4000);
            
                synchronized(Book1){
                    System.out.println("student 1 acquired book" + Book1);
                    Thread.sleep(4000);
                      synchronized(Book2){
                    System.out.println("student 1 acquired book" + Book2);
                     Thread.sleep(4000);
                      synchronized(Book3){
                    System.out.println("student 1 acquired book" + Book3);
                     Thread.sleep(4000);
                }}}}

            catch( Exception e){
                e.printStackTrace();
}} 
else{
         try{
             System.out.println("student 2  enter" );
Thread.sleep(4000);// if we write in reverse order or not in same order deadlock ocuurs beause a time will be come student 1 and student 2 want to get same book and it is permanently locked and cpu running
                Thread.sleep(4000);
                synchronized(Book1){
                    System.out.println("student 2 acquired book" + Book1);
                     Thread.sleep(4000);
                      synchronized(Book2){
                    System.out.println("student 2 acquired book" + Book2);
                     Thread.sleep(4000);
                      synchronized(Book3){
                    System.out.println("student 2 acquired book" + Book3);
                     Thread.sleep(4000);
                }}}}

            catch( Exception e){
                e.printStackTrace();
}} }}



public class onebyoneacces {
    public static void main(String[] args) {
      // A ki = new A();
        Thread a = new Thread();
        Thread b = new Thread();
        a.setName("sagar");
        b.setName("alok");
        a.start();
        b.start();
        }}
