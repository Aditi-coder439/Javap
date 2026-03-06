import java.util.*;
public class Switch1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter aplpha");
        String n = sc.nextLine();
        switch(n){
            case "a" : System.out.println("gay");
             break;
            case "b" :System.out.println("lesbo");
            break;
            case "c" : System.out.println("bi");
            break;
           case "d" :System.out.println("straight");
           break;
           default: System.out.println("hahh");
           


        }
    }
}