import java .util.*;
public class Condition {
    public static void main(String[] args) {
        System.out.println("Enter two numbers a&b");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if(a>b){
            System.out.println("a is greater ");

        }
        else if(a==b){
            System.out.println("Equal");
        }
        else {
            System.out.println("b is greater");
        }
        

    }
    
    
}