import java.util.Scanner;
public class FibonacciNumbers {
    public static void main (String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no terms");
        int n =sc.nextInt();
        int a=0;
        int b=1;
        for ( int i=1; i<=n; i++){
            System.out.println(a+" ");
            int c =a+b;
            a=b;
            b=c;


        

        }
        
    }
    
}
