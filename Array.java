// take input from user in array search a givem number in array and print the index of that number;
import java.util.Scanner;
public class Array {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int numbers []= new int [size];
        for (int i = 0 ; i < size ; i++){
            numbers [i] = sc.nextInt();
                }
                int x = sc.nextInt();
                for (int i=0; i<numbers.length; i++){
                    if (numbers[i]==x){
                        System.out.println("X found at index no :"+i);
                    }
                    else {
                         System.out.println("invalid number enter the valid number");
                    }
        
    }

    
}
}
