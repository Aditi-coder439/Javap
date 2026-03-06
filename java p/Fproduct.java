import java.util.*;
public class Fproduct {
    public static int Calculate(int a,int b){
        int p=a*b;
        return p;
    }
    





    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a and b");
        int a =sc.nextInt();
        int b =sc.nextInt();
        int p= Calculate(a,b);
        System.out.println("Product is"+p);

    }
}
