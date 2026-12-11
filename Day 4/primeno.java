import java.util.Scanner;
public class primeno {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int a = 1;
        if(n > 1){
            for(int i = 2;i <= n-1;i++){
                if(n % i == 0){
                    a = 0;
                    break;
                }
            }if(a == 1){
                System.out.println("Prime Number");
            }else{
                System.out.println("Not a Prime Number");
            }
        }else if (n==1) {
            System.out.println("Neither Prime nor Composite");
        }else{
            System.out.println("Invalid Number");
        }
    }
}