import java.util.Scanner;
public class fact{
    static int factorial(int n){
        if(n == 1 || n == 0){
            return 1;
        }
        return n * factorial(n - 1);
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter no : ");
        
        int n = s.nextInt();
        int r = factorial(n);
        System.out.println("Factorial of " + n + " is " + r);
        
        s.close();
    }
}