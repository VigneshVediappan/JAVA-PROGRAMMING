import java.util.Random;
class rock_paper_scissor {
    static void display(){
        System.out.println("1 . Rock ");
        System.out.println("2 . Paper");
        System.out.println("3 . Scissors");
        System.out.println("Choose any number from 1 to 3...");
    }
    static int computer(){
        Random r = new Random();
        int b = r.nextInt(3) + 1;
        System.out.println("System's option : "+ b);
        return b;
    }
    static void check(int a,int b){
        if(a == b){
            System.out.println("Draw...Please try again...");
        }else if(a == 1 && b ==2){
            System.out.println("Computer Wins!..");
        }else if(a == 1 && b == 3){
            System.out.println("You Win ...");
        }else if(a == 2 && b == 1){
            System.out.println("You Win ...");
        }else if(a == 2 && b == 3){
            System.out.println("Computer Wins!...");
        }else if(a == 3 && b == 1){
            System.out.println("Computer Wins!...");
        }else if(a == 3 && b == 2){
            System.out.println("You Win ...");
        }else{
            System.out.println("Invalid Number please Enter a Number B/W 1-3...");
        }
    }
    
    public static void main(String[] args){
        rock_paper_scissor.display();
        int a = 2;
        int c = computer();
        rock_paper_scissor.check(a,c);
        
    }
}