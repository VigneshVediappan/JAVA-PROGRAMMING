import java.util.Scanner;
class nested_if{
    public static void main(String[] args){
        Scanner v = new Scanner(System.in);

        System.out.print("Enter Your Password to Enter Inside the Room:");
        int a = v.nextInt();

        System.out.print("Enter your name:");
        String b = v.next();

        if (a == 1024){
            System.out.println("You can Enter Inside");
            if ("qwerty".equals(b)){
                System.out.println("You can access all features");
            }else{
                System.out.println("You cannot access the features");
            }
        }else{
            System.out.println  ("You Cannot Enter(Wrong Password)");
        }
        v.close();
    }
}