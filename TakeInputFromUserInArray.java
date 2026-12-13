import java.util.*;
public class TakeInputFromUserInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array");
        int size = sc.nextInt();
        int Marks [] = new int[size];
        for( int i = 0 ; i < size; i++ ){
            System.out.print("Enter the elements of an array:");
        Marks[i]= sc.nextInt();
        }
        
        for (int i=0; i<size; i++){
            System.out.println("Element at index " + i + ": " + Marks[i]);
        }

    }


}
