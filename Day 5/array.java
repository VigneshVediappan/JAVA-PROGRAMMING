import java.util.Arrays;
public class array {
    public static void main(String[] args){
        int[] n = {12,25};
        
    //Updating an Array element........
        n[1]=43;
        System.out.println(n[1]);
        
        
    //initialization types......
        n = new int[4];
        n[0] = 1;
        n[1] = 2;
        n[2] = 3;
        n[3] = 4;
        for(int i = 0;i < n.length ;i++){
            System.out.println(n[i]);
        }
        
        
    //Changing the Array Size.........
        n = new int[3];
        System.out.println(n[2]);
        
        
    //Accessing all Array Elements........
    //Method 1.....
        for(int i = 0;i < n.length ;i++){
            System.out.println(n[i]);
        }
        
        
    //Method 2.......
        System.out.println(Arrays.toString(n));
    }
}
