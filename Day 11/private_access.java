class Student{
    
    private String name;
    private int age;
    
    public void setname(String name){
        this.name = name;
    }
    public String getname(){
        return name;
    }
    public void setage(int age){
        if(age > 0 && age < 100){
            this.age = age;
        }else{
            System.out.println("Invalid value...");
        }
    }
    public int getage(){
        return age;
    }
}
public class private_access {
    public static void main(String[] args){
        
        Student a = new Student();
        
        a.setname("Gabimaru");
        a.setage(24);
        
        System.out.println(a.getname());
        System.out.println(a.getage());
    }
}