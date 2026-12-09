public class practice2 {
    public static void main(String[] args){
        int a = 2;
        int b = 3;
        int c = a;
        System.out.println(a=b);
        System.out.println(b=c);

        int[] marks = {85,96,86,87,79};
        double avg = (marks[0]+marks[1]+marks[2]+marks[3]+marks[4])/5;
        System.out.println(avg);
        int sum = marks[0]+marks[1]+marks[2]+marks[3]+marks[4];
        System.out.println(sum);
    }
}
