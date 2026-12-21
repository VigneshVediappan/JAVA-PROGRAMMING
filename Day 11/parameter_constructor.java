class parameter_constructor{  
    String name;
    int age;
    parameter_constructor(String x,int y){
        name = x;
        age = y;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
    public static void main(String[] args){
    parameter_constructor a = new parameter_constructor("Mikey",20);
    parameter_constructor b = new parameter_constructor("Luffy",19);
    a.display();
    b.display();
    }
}