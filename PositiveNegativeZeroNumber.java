import java.util.*;
public class PositiveNegativeZeroNumber {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the Number");
        int n = sc.nextInt();
        if (n==0){
            System.out.println("The Value is zero");
        }
        else if (n>0) {
            System.out.println("The the Number is positive");
            
        }
        else {
            System.out.println("the number is nagative");
        }
    }
    
}
