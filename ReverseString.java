import java.util.*;;
public class ReverseString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String");
        String Name = sc.nextLine();
        for(int i=Name.length()-1; i>=0;i--){
            System.out.print(Name.charAt(i));

        }


    }
    
}
