public class student {
    String details;
    int detail;
    int detail1;
    void student_det(){
        System.out.println("Name : " + details);
        System.out.println("Roll:No : " + detail);
        System.out.println("Mark : " + detail1);
    }
    public static void main(String[] args){
        student a = new student();
        a.details = "Abcd...";
        
        a.detail = 71073;

        a.detail1 = 97;
        
        a.student_det();
    }
}