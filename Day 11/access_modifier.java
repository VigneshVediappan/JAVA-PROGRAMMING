class Employees{
    private int salary = 60000;
    int age = 25;
    protected String dept = "IT";
    public String name = "Eroo";
    
    public void display(){
        System.out.println(salary);
        System.out.println(age);
        System.out.println(dept);
        System.out.println(name);
    }
}
public class access_modifier {
    public static void main(String[] args){
        Employees a = new Employees();
        a.display();
        System.out.println("Name : "+ a.name);
        System.out.println("Age : "+ a.age);
        
    }
}