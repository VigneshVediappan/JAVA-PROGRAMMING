public class methods {
    static double mul(double a , double b){
        return a*b;
    }
    static int round(double a){
        return (int) a;
    }
    public static void main(String[] args){
        System.out.println(mul(12,23.4));
        System.out.println(round(23.87));
    }
}