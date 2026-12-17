public class pass_by_value {
    static void change(String x){
        x = "Helloo...";
        System.out.println("2...."+ x);    }
    public static void main(String[] args){
        String a = "Hiii.....";
        System.out.println("1...." + a);
        change(a);
        System.out.println("3...." + a );
    }
}