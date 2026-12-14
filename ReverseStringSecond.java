import java.util.*;;
public class ReverseStringSecond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.err.println("enter the the string");
        String Name= sc.nextLine();
        StringBuilder sb = new StringBuilder(Name);
        System.out.print(sb.reverse());

    }
    
}
