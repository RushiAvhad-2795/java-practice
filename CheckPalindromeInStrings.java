import java.util.Scanner;
public class CheckPalindromeInStrings {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String ");
        String Name = sc.nextLine();
        String Rev="";
        for(int i=Name.length()-1; i>=0; i--){
            Rev = Rev+Name.charAt(i);


        }
        if(Name.equals(Rev)){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }
            

    }
    
}
