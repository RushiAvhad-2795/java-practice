import java.util.*;


public  class EvenOdd {
    public static void main (String args []){
    Scanner sc = new Scanner (System.in);
    System .out.println("Enter a number to check even odd");
    int x= sc.nextInt();
    if (x % 2 == 0){
        System.out.println("The Number is even ");
    }
    else {
        System.out.println("The Number is odd ");
    }
    } 
}
