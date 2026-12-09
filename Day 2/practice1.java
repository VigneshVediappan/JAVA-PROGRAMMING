import java.util.Scanner;
public class practice1 {
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);

        System.out.print("Enter a number:");
        
        int a = n.nextInt();

        if(a >=0){
            System.out.println("Positive");
        }else{
            System.out.println("Negative");
        }

        System.out.print("Enter a number:");
        int b = n.nextInt();

        if(b%2 == 0){
            System.out.print("Even");
        }else{
            System.out.print("Odd");
        }
        n.close();
    }
}