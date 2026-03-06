import java.util.*;
public class Table {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter n");
        int n = sc.nextInt();
        for(int i=1;i<=10;i++){
            int T = i*n;
            System.out.println(n +"*" + i +"=" + T );
        }



        
    }
    
}
