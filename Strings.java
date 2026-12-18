import java.util.Scanner;
public class Strings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String ");
        String Name = sc.nextLine();
        System.out.println("The Length of String is : "+Name.length());
        System.out.println("The Uppercase of String is : "+Name.toUpperCase());
        System.out.println("The Lowercase of String is : "+Name.toLowerCase());
        System.out.println("The Character at 3rd Position is : "+Name.charAt(2));
        System.out.println("The Index of Character 'a' is : "+Name.indexOf('a'));
        System.out.println("The Substring from 2nd to 5th Position is : "+Name.substring(0,3));
    }
    
}
