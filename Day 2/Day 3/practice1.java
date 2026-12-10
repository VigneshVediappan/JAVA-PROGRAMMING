import java.util.Scanner;
public class practice1 {
    public static void main(String[] args){
        Scanner n = new Scanner(System.in);
        int a;
        
        do { 
            System.out.println("___menu___");
            System.out.println("1 . Home");
            System.out.println("2 . Settings");
            System.out.println("0 . Exit");
            a = n.nextInt();
        } while (a != 0);
        System.out.println("Exited ");
        n.close();
    }
}