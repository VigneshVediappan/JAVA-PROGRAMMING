public class even_odd {
    static void oddeven(int a){
        if(a % 2 == 0){
            System.out.println("Even");
        }else{
            System.out.println("Odd");
        }
    }
    public static void main(String[] args){
        oddeven(5);
    }
}