import java.util.Scanner;

public class Arrayfind {
    
    public static void main(String args[]){
        System.out.println("Enter size");
        Scanner sc =new Scanner(System.in);
        int size=sc.nextInt();
        int [] number=new int [size];
        System.out.println("Enter elements");
        
        for(int i=0;i<size;i++){
            number[i]=sc.nextInt();
        }//input
        System.out.println("Enter x");
        int x=sc.nextInt();
         for(int i=0;i<size;i++){
            if(number[i]==x){
                 System.out.println(" found at index " + i);

            }
           
        }//output
    }

    
}
    

