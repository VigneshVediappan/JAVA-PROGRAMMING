class constructor{  
    String name;
    int age;
    constructor(){
        name = "MIKEY";
        age = 20;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
    public static void main(String[] args){
    constructor a = new constructor();
    a.display();
    }
}