import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE,ElementType.CONSTRUCTOR,ElementType.METHOD})

@interface Cricketplayer{
     String fan () default "sagar";
    int age();
    String country();
    

}
@Cricketplayer(age =12,country="india")
class  ViratKohil{ 
    private int innings;

@Cricketplayer(age =12,country="india")
    public ViratKohil() {
    }

    @Cricketplayer(age =12,country="india")
    public int getInnings() {
        return innings;
    }

    public void setInnings(int innings) {
        this.innings = innings;
    }  

}
class Anotations{
    public static void main(String[] args) {
        ViratKohil vk = new ViratKohil();
        vk.setInnings(1);
        System.out.println(vk.getInnings());
    
        Class<? extends ViratKohil> c=vk.getClass();    
        System.out.println(c);
         c.getAnnotation(Cricketplayer.class);
         Cricketplayer cp= (Cricketplayer) c.getAnnotation(Cricketplayer.class);
         int age=cp.age();
         String city=cp.country();
         String FAN = cp.fan();
         System.out.println("info" +"  "+ age + "  " + city +"  " + FAN);
     
      
  

   
     
        
    }

}
/*  out put 
1
class ViratKohil
info  12  india  sagar
*/