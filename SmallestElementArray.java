import java.util.*;
public class SmallestElementArray {
    public static void main (String args []){
        Scanner sc = new Scanner(System.in);
        System.err.println("Enter the size of an array");
        int size = sc.nextInt();
        int marks[]=  new int[size];
        for(int i=0; i<size; i++){
            System.out.println("enter the elements in array");
            marks[i]= sc.nextInt();

        }
        int min = marks[0];
        for (int i=1; i<size; i++){
            if (marks[i]<min){
                min = marks[i];
            }
        }
        System.out.println("The Smallest element of an Array is : "+min);
    }
    
}
