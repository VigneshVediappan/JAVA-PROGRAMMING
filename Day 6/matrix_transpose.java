import java.util.Scanner;
public class matrix_transpose{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter rows for matrix : ");
        int r = s.nextInt();
        System.out.print("Enter columns for matrix : ");
        int c = s.nextInt();
        
        int[][] a = new int[r][c];
        int[][] b = new int[c][r];
        
        System.out.println("Enter elements : ");
        for(int i = 0;i < r;i++){
            for (int j = 0;j < c;j++){
                a[i][j] = s.nextInt();
            }
        }
        for(int i = 0;i < r;i++){
            for(int j = 0; j < c;j++){
                b[j][i] = a[i][j];
            }
        }
        
        System.out.println("Transpose matrix : ");
        for(int i = 0;i < c;i++){
            for(int j = 0; j < r;j++){
                System.out.print(b[i][j] + " ");
            }
            System.out.println();
        }
        s.close();
    }
}