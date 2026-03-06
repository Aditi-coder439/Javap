import java.util.*;
public class FFactorial {
    public static void Fac(int n){
        int faco=1;
        if(n<0){
            System.out.println("postive value only");
             return;
        }
       
        else{
        for(int i=n;i>=1;i--){
            
            faco=faco*i;
            
        }
    }
        System.out.println(faco);
        
        return;
    }




    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n");
        int n=sc.nextInt();
        Fac(n);

    }
    
}
