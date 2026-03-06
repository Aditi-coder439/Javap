import java.util.*;
public class Arraysmarks {
    public static void main(String args[]){
        System.out.println("Enter n");
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int [] marks=new int [n];
        for(int i=0;i<n;i++){
            marks[i]=sc.nextInt();
        }//input
         for(int i=0;i<n;i++){
            System.out.println(marks[i]);
        }//output
    }

    
}
