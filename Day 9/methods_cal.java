import java.util.Scanner;
public class methods_cal{
    static int add( int a ,int b){
        return a+b;
    }
    static int sub( int a ,int b){
        return a-b;
    }
    static int mul( int a ,int b){
        return a*b;
    }
    static int div( int a ,int b){
        return a/b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 2 numbers : ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.print("Enter a choice (add , sub , mul , div) : ");
        String choice = sc.next();
        if("add".equals(choice)){
            int c=add(a,b);
            System.out.println(c);
        }
        else if("sub".equals(choice)){
            int c=sub(a,b);
            System.out.println(c);
        }
        else if("mul".equals(choice)){
            int c=mul(a,b);
            System.out.println(c);
        }
        else if("div".equals(choice)){
            int c=div(a,b);
            System.out.println(c);
        }
        else{
            System.out.println("invalid choice");
        }
    }
}