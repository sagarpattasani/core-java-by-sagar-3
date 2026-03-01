class  A extends Thread{
    @Override
    public void run(){
    String name = Thread.currentThread().getName();
    if (name.equals("spellcheck")) {
       spellcheck();
     }
else if (name.equals("autosaving")){
                  autosaving();
        }
     else{
     typing();
       }
    }
    public void spellcheck(){
        try{
        for (int i = 0; i < 3; i++) {
            System.out.println(" spellcheck");  
            Thread.sleep(4000);   
        }}
        catch(Exception e){
            e.printStackTrace();
        }}
    public void autosaving(){
        try{
        for (;;) {
            System.out.println(" auto saving");
              Thread.sleep(4000);  
            
        }
        
    }
    catch(Exception e){
            e.printStackTrace();
    }  }
       public void typing(){
        try{
       for (;;) {
            System.out.println(" type");// goes infinite due to autosaving it is a demons thread it depend upon user thread how many tinmes goes 
             Thread.sleep(4000);   
       }
    }
    catch(Exception e){
            e.printStackTrace();
    }}}
public class demons {
    public static void main(String[] args) {
        A a= new A();


        Thread t = new Thread(a);
        Thread c= new Thread(a);
        Thread k = new Thread(a);
        t.setName("spellcheck");
        c.setName("autosaving");
        k.setName("typing");
       k.setDaemon(true);

        t.start();
        c.start();
        k.start();
        
    }
    
}
