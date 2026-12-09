import java.util.Scanner;

public class electricitybill {
    public static void main(String[] args){
        Scanner n = new Scanner(System.in);
        System.out.print("Enter the no:of Units : ");
        int units = n.nextInt();
        double bill;

        if(units < 0){
            System.out.println("Invalid Input");
        }else if(units <= 100){
            bill = units*1.5;
            System.out.println("Bill : " + bill);
        }else if(units <= 200){
            bill = (100*1.5) + ((units-100)*2.5);
            System.out.println("Bill : " + bill);
        }else if(units <= 300){
            bill = (100*1.5) + (100*2.5) + ((units-200)*3.5);
            System.out.println("Bill : " + bill);
        }else{
            bill = (100*1.5) + (100*2.5) + (100*3.5) + ((units-300)*5);
            System.out.println("Bill : " + bill);
        }
        n.close();
    }
}
