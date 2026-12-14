//TAKE A MATRIX AS INPUT FROM THE USER SEARCH FOR GIVEN NUMBER X AND PRINT THE INDICES AT WHICH IT OCCURS
import java.util.Scanner;
public class TwoDArrayXFind {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of rows");
        int rows = sc.nextInt();
        System.out.println("enter the size of cols");
        int cols = sc.nextInt();
        int numbers [][]= new int[rows][cols];
        for (int i = 0 ; i<rows; i++){
            for (int j=0; j<cols; j++){
                
                numbers [i][j]=sc.nextInt();
            }
            
        }
        System.out.println("enter the value of x");
        int x= sc.nextInt();
        for(int i=0; i<rows; i++){
            for (int j=0; j<cols; j++){
                if (numbers [i][j]==x){
                    System.out.println("X found at location("+ i +","+ j +  ")");
                }
                
            }
        }

    }
    
}
