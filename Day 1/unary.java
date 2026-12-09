public class unary {
    public static void main(String[] args){
        int a = 10;
        System.out.println(+a);
        System.out.println(-a);
        
        boolean haspass = true;
        System.out.println(!haspass);

        int b = 10;
        int c = ++b;
        System.out.println(b);
        System.out.println(c); 

        int x = 10;
        int y = x++;
        System.out.println(x);
        System.out.println(y);
        
        int q = 10;
        int w = --q;
        System.out.println(q);
        System.out.println(w);

        int n = 10;
        int m = n++;
        System.out.println(n);
        System.out.println(m);
    }
}
