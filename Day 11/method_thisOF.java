class student {
    String name = "Luffy";
    void display(){
        System.out.println(name);
    }
    void show(student s){
        s.display();
    }
    void callDisplay(){
        show(this);
    }
}
public class method_thisOF{
    public static void main(String[] args){
        student s1 = new student();
        s1.callDisplay();
    }
}