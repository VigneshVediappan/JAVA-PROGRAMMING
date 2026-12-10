public class loopcontrol {
    public static void main(String[] args){
        for ( int i = 1 ; i <= 30 ; i ++){
            if(i % 5 == 0){
                continue;
            }
            if (i == 27){
                break;
            }
            System.out.println(i);
        }
    }
}