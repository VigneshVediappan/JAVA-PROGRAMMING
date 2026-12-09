import java.util.Scanner;
public class practice5{
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);

        System.out.print("Enter year : ");
        int a = n.nextInt();

        if(a % 4 == 0){
            System.out.println("It is Leap Year");
        }else{
            System.out.println("It is Not a Leap Year");
        }
        n.close();
    }
}