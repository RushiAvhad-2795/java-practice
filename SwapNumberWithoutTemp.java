import java.util.Scanner;
public class SwapNumberWithoutTemp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of a ");
        int a = sc.nextInt();
         System.out.println("Enter the value of a ");
        int b = sc.nextInt();
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("after swapping");
        System.out.println("a="+a);
         System.out.println("b="+b);
    }
    
}
