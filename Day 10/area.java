public class area {
    static int Area(int l, int b){
        return l*b;
    }
    static double Area1(double r){
        return 3.14*r*r;
    }
    static int Area3(int s){
        return s*s;
    }
    public static void main(String[] args){
        int l = 10;
        int b = 20;
        int a = Area(l,b);
        System.out.println(a);
        
        double r = 15;
        System.out.println(Area1(r));
        
        int s = 93;
        System.out.println(Area3(s));
    }
}