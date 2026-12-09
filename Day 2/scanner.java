import java.util.Scanner;
public class scanner{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);

        System.out.println("Enter your favourite number:");
        int a = s.nextInt();

        System.out.println("Enter your favourite hobby:");
        String b = s.nextLine();

        System.out.println("Enter your favourite decimal number:");
        double c = s.nextDouble();

        System.out.println("Is this true or false ?");
        boolean d = s.nextBoolean();

        System.out.println();
        System.out.println(a);
        System.out.println(b); 
        System.out.println(c);
        System.out.println(d);

        s.close();
    }
}