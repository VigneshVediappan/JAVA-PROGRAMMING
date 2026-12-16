import java.util.Scanner;
public class matrix_greatest{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter no:of rows : ");
        int r = s.nextInt();
        System.out.print("Enter no:of columns : ");
        int c = s.nextInt();
        
        int[][] a = new int[r][c];
        
        System.out.println("Enter matrix elements : ");
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c;j++){
                a[i][j] = s.nextInt();
            }
        }
        
        int max = a[0][0];
        int m = 0;
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c;j++){
                if (a[i][j] > max){
                    m = max;
                    max = a[i][j];
                }
            }
        }
        System.out.println("Greatest no : ");
        System.out.println(max);
        System.out.println("2nd Greatest no : ");
        System.out.println(m);
        s.close();
    }
}