import java.util.*;

public class Twodarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows and cols");
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] numbers = new int[rows][cols];
        
        // Input
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                numbers[i][j] = sc.nextInt();
            }
        }
        int x=sc.nextInt();
        
        // Output
        System.out.println("output ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (numbers[i][j]==x) {
                    System.out.println("x is is found in "+","+i+" "+j);
                    
                } 
            }
             System.out.println();
            
        }
        

    }
}
