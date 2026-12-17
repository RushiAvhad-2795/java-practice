import java.util.Scanner;
public class LargestElementArray {
    public static void main (String args []){
        Scanner sc = new Scanner(System.in);
            System.out.println("Enter the size of array");
            int size= sc.nextInt();
            int Marks []= new int [size];
            for (int i=0 ; i<size; i++){
                Marks [i]=sc.nextInt();

            }
            int max = Marks[0];
            for (int i =1 ; i<size;i++){
                if (Marks[i]>max){
                   max = Marks[i];
                }
            }
            System.out.println("The Largest Element of Arry : "+max);
        
    }
    
}
