import java.util.Scanner;
public class arrinput {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter Size : ");
        int n = s.nextInt();
        int[] a = new int[n];
        
        System.out.println("Enter " + n + " Elements");
        for(int i = 0;i < n;i++){
            a[i] = s.nextInt();
        }
        System.out.println("Elements are");
        for(int i = 0;i < n;i++){
            System.out.print(a[i] +" ");
        }
        s.close();
    }
}
