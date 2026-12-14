import java.util.Scanner;
public class matrix_multiply {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter rows for matrix 1 : ");
        int r1 = s.nextInt();
        System.out.print("Enter columns for matrix 1 : ");
        int c1 = s.nextInt();
        System.out.print("Enter rows for matrix 2 : ");
        int r2 = s.nextInt();
        System.out.print("Enter columns for matrix 2 : ");
        int c2 = s.nextInt();
        
        if(c1 != r2){
            System.out.println("ERROR , Check size of row 1 and column 2");
        }else{ 
            int[][] m1 = new int[r1][c1];
            int[][] m2 = new int[r2][c2];
            int[][] m3 = new int[r1][c2];
            
            System.out.println("Enter matrix 1 elements : ");
            for(int i = 0;i < r1;i++){
                for(int j = 0;j < c1;j++){
                    m1[i][j] = s.nextInt();
                }
            }
            
            System.out.println("Enter matrix 2 elements : ");
            for(int i = 0;i < r2;i++){
                for(int j = 0;j < c2;j++){
                    m2[i][j] = s.nextInt();
                }
            }
            
            System.out.println("Multiplication matrix: ");
            for(int i = 0;i < r1;i++){
                for(int j = 0;j < c2;j++){
                    m3[i][j] = 0;
                    for(int k = 0;k < c1;k++){
                        m3[i][j] = m3[i][j] + m1[i][k] * m2[k][j];
                    }
                }
            }
            
            for(int i = 0;i < r1;i++){
                for(int j = 0;j < c2;j++){
                    System.out.print(m3[i][j] + " ");
                }
                System.out.println();
            }
        }
        s.close();
    }
}