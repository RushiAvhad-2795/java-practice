import java.util.*;;
public class StringToCharConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the name :");
        String Name = sc.nextLine();
        for (int i=0; i<Name.length(); i++)
            System.out.println(Name.charAt(i));
    }
    
}
