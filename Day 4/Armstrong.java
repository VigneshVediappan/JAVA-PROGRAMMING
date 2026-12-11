import java.util.Scanner;
public class Armstrong {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int a = s.nextInt();
        int b = a;
        int d = a;
        int c = 0;
        int sum = 0;
        
        if (a < 0) {
            System.out.println("Not an Armstrong Number");
        } else {
            do {
                d = d / 10;
                c++;
            } while (d != 0);
            d = a;
            while (d != 0) {
                int n = d % 10;
                sum = sum + (int)Math.pow(n, c);
                d = d / 10;
            }
            if (sum == b) {
                System.out.println(b + " is an Armstrong Number.");
            } else {
                System.out.println(b + " is not an Armstrong Number.");
            }
        }
        s.close();
    }
}