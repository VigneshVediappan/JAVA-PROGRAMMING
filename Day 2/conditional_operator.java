import java.util.Scanner;

public class conditional_operator{
    public static void main(String[] args){
        Scanner n = new Scanner(System.in);
        System.out.print("Enter a no : ");
        int a = n.nextInt();

        String b = (a%2 == 0)? "Even":"Odd";
        System.out.println(b);
    }
}
