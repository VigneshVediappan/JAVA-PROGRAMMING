import java.util.Scanner;
public class practice4 {
    public static void main(String[] args){
        Scanner n = new Scanner(System.in);

        System.out.print("Enter no 1 :");
        int a = n.nextInt();

        System.out.print("Enter no 2 :");
        int b = n.nextInt();

        System.out.print("Enter no 3 :");
        int c = n.nextInt();

        if(a > b && a > c){
            System.out.println("a is greater no");
        }
            if(b > a && b > c){
                System.out.println("b is greater no");
            }
                if(c > a && c > b){
                    System.out.println("c is greater no");
                }
        n.close();
    }
}