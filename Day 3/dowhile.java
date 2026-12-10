public class dowhile {
    public static void main(String[] args){
        int i = 1;
        int s = 0;
        
        do { 
            s = s+ i;
            i++;
        } while (i <= 5);
        System.out.println(s);
    }
}
