import java.util.Scanner;
public class sum_of_digit {
    static int sum(int n){
        if(n == 0){
            return 0;
        }else{
            return (n % 10) + sum(n / 10);
        }
    }  
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a no : ");
        int num = s.nextInt();
        System.out.println("Sum of Digits " + num + " is " + sum(num));
        s.close();
    }
}