import java.util.Scanner;
class if_else{
    public static void main(String[] args){
        Scanner v = new Scanner(System.in);

        System.out.print("Enter Your Password to Enter Inside the Room:");
        int a = v.nextInt();

        if (a == 1024){
            System.out.print("You can Enter Inside");
        }else{
            System.out.print("You Cannot Enter(Wrong Password)");
        }
        v.close();
    }
}
