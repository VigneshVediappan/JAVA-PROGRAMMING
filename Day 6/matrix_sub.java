import java.util.Scanner;
public class matrix_sub{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter no:of rows : ");
        int r = s.nextInt();
        System.out.print("Enter no:of columns : ");
        int c = s.nextInt();
        
        int[][] a = new int[r][c];
        int[][] b = new int[r][c];
        int[][] x = new int[r][c];
        
        System.out.println("Enter elements for matrix a :");
        for(int i = 0;i < r;i++){
            for(int j = 0;j < c;j++){
                a[i][j] = s.nextInt();
            }
        }
        
        System.out.println("Enter elements for matrix b :");
        for(int i = 0;i < r;i++){
            for(int j = 0;j < c;j++){
                b[i][j] = s.nextInt();
            }
        }
        
        for(int i = 0;i < r;i++){
            for(int j = 0;j < c;j++){
                x[i][j] = a[i][j] - b[i][j];
            }
        }
        
        System.out.println("Subtraction Matrix : ");
        for(int i = 0;i < r;i++){
            for(int j = 0;j < c;j++){
                System.out.print(x[i][j] + " ");
            }
            System.out.println();
        }
        s.close();
    }
}