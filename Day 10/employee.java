public class employee {
    String name;
    int salary;
    void details(){
        System.out.println("Name : " + name);
        System.out.println("Salary : " + salary);
    }
    public static void main(String[] args){
        employee a = new employee();
        a.name = "Zoro";
        a.salary=336;
        a.details();
    }
}