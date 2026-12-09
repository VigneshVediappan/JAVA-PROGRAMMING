import java.util.Scanner;
public class practice2 {
    public static void main(String[] args){
        Scanner n = new Scanner(System.in);

        System.out.print("Enter Age : ");
        int age = n.nextInt();

        System.out.print("Enter Citizenship : ");
        String c = n.next();

        if(age >= 18){
            System.out.println("Age is verified");
            if("indian".equals(c)){
                System.out.println("Citizenship is verified");
                System.out.println("You are Eligible for Voting");
            }
        }else{
                System.out.println("You are not Eligible for voting");
        }
        n.close();
    }
}
