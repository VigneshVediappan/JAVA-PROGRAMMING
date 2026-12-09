import java.util.Scanner;
public class practice3 {
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);

        System.out.print("Enter no 1: ");
        int a = n.nextInt();

        System.out.print("Enter no 2: ");
        int b = n.nextInt();

        if(a == b){
            System.out.println("a and b are equal");
        }else if(a > b){
            System.out.println(a);
        }else{
            System.out.println(b);
        }
        n.close();
    }   
}
