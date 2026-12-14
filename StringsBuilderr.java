import java.util.Scanner;
public class StringsBuilderr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder("Hello");
        System.out.println(sb);

        //print according to index number
        System.out.println(sb.charAt(0));

    // replace the single char from string; also replacing the char
        sb.setCharAt(0, 'T');
        System.out.println(sb);

        //Adding the char in string from backside
        sb.append(" Ji");
        System.out.println(sb);

        //insert the char where you want
        sb.insert(5, " Heyyy");
        System.out.println(sb);

        // find the length of string
        System.out.println(sb.length());
    }
    
}
