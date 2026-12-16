import java.util.*;;
public class LargestOfThree {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the value of a");
        int a = sc.nextInt();
        System.out.println("enter the value of b");
        int b = sc.nextInt();
        System.out.println("enter the value of c");
        int c = sc.nextInt();
        int max=0;
        if(a>b && a>c){
            max=a;

            }
            else if (b>c && b>a){
                max=b;
            
        }
        else{
            max=c;
        }
        System.out.println("The maximum value is "+max);

    }
    
}
