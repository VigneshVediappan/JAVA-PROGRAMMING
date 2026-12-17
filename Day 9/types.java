public class types {
    String exit;
    static void greet(){
        System.out.println("Welcome !... ");
    }
    void thank(){
        System.out.println("Byeeeee ..." + exit);
    }
    public static void main(String[] args){
        greet();
    
        types a = new types();
        a.exit = " See u Next Time";
        a.thank();
    }
}