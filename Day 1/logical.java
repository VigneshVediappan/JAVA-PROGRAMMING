public class logical {
    public static void main(String[] args){
        int attendence = 80;
        boolean feepaid = true;
        System.out.println(attendence >= 75 && feepaid);

        boolean hasID = false;
        boolean haspass = true;
        System.out.println(hasID || haspass);
        
        boolean isAbsent = false;
        System.out.println(!isAbsent);
    }
}
