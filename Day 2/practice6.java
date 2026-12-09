import java.util.Scanner;
public class practice6 {
    public static void main(String[] args){
        Scanner n = new Scanner(System.in);
        
        System.out.print("Enter Purchase amount : ");
        int a = n.nextInt();
        double c = a * 0.2;
        double d = a * 0.1;
        double e = a * 0.05;

        if(a >= 5000){
            System.out.println("Discount applicable.");
            System.out.print("Enter Membership : ");
            String b = n.next();
            if("premium".equals(b)){
                System.out.println("20 % Discount.");
                System.out.println(a - c);
            }if("regular".equals(b)){
                    System.out.println("10 % Discount.");
                    System.out.println(a - d);
            }
        }
        if(a >= 2000 && a < 5000){
            System.out.println("5 % Discount Applicable.");
            System.out.println(a-e);
        }
        n.close();
    }  
}