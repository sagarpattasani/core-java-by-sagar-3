public class multithreading {
    public static void main(String[] args) throws InterruptedException {
        System.out.println(" applicatin start ");
        Thread t= new Thread();
        System.out.println(t.getName());
        System.out.println(t.getPriority());
         Thread.sleep(5000);
        System.out.println();
        t.setName(" uttam` ");
        t.setPriority(4);
    
        System.out.println(t.getName());
        System.out.println(t.getPriority());
        for (int i = 0; i < 10; i++) {
            System.out.println("uatam");
            
        }

        
    }
    
}
