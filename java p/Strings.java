import java.util.*;

public class Strings {
    public static void main(String[] args) {
        String name= "Audio";
        Scanner sc = new Scanner(System.in);
        String FullName = sc.nextLine();
        System.out.println(FullName);
        System.out.println(name+" "+FullName);//concatenation
        System.out.println(FullName.length());//length
        //charAt
        for(int i=0; i< FullName.length();i++){
            System.out.println(FullName.charAt(i));
        }
        //compare
        if(name.compareTo(FullName)==0){
            System.out.println("Strings r equal");
        }
        else{
            System.out.println("not equal");
        }
        String Sub= FullName.substring(1,5);
        System.out.println(Sub);
            
        }


    }
    

