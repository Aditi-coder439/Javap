import java.util.*;

public class If {
    public static void main(String[] args) {
       System.out.println("Enter age");
       Scanner sc = new Scanner(System.in);
       int Age = sc.nextInt();
       if(18<=Age){
        System.out.println("Adult");

       }
       else{
        System.out.println("Not Adult");
       }
        
    }
    
}
