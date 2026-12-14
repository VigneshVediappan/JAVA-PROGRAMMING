import java.util.Scanner;
public class array3D {
    public static void main(String[] args){
        Scanner a = new Scanner(System.in);
        System.out.print("Enter no:of rows : ");
        int r = a.nextInt();
        System.out.print("Enter no:of columns : ");
        int c = a.nextInt();
        System.out.print("Enter no:of sections : ");
        int s = a.nextInt();
        int[][][] arr = new int[s][r][c];
        
        System.out.println("Enter elements : ");
        for(int i = 0; i < s; i++){
            for(int j = 0; j < r; j++){
                for(int k = 0; k < c; k++){
                    arr[i][j][k]=a.nextInt();
                }
            }
        }
        
        for(int i = 0; i < s; i++){
            System.out.println("Block " + i);
            for(int j = 0; j < r; j++){
                for(int k = 0; k < c; k++){
                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println();
            }
        }
        a.close();
    }
}