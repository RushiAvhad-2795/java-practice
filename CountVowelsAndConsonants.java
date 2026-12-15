import java.util.*;
public class CountVowelsAndConsonants {
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string");
        String Name = sc.nextLine();
        int Vowel = 0;
        int Consonants=0;
        for(int i=0; i<Name.length();i++){
            char ch= Character.toLowerCase(Name.charAt(i));
        
        if(ch>='a' && ch<='z'){

        
        if(ch=='a'|| ch=='e'|| ch=='i'|| ch=='o'|| ch=='u'){
            Vowel++;

        }
        else{
           Consonants++;

        }

    }
    }
            System.out.println("Vowel = "+Vowel);
            System.out.println("Consonants = "+Consonants);
}

}
