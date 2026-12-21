class constructor_overloading {
    String name;
    int age;
    String dept;
    
    constructor_overloading(){
        name = "Nothing";
        age = 0;
        dept = "Nothing";
    }
    constructor_overloading(String a){
        name = a;
        age = 1;
        dept = "Not assigned";
    }
    constructor_overloading(String a,int b){
        name = a;
        age = b;
        dept = "Not available";
    }
    constructor_overloading(String a,int b,String c){
        name = a;
        age = b;
        dept = c;
    }
    void display(){
        System.out.println();
        System.out.println("Name : "+name);
        System.out.println("Age : "+age);
        System.out.println("Department : "+dept);
    }
    public static void main(String[] args){
        constructor_overloading x = new constructor_overloading();
        constructor_overloading x1 = new constructor_overloading("Mikey");
        constructor_overloading x2 = new constructor_overloading("Luffy",19);
        constructor_overloading x3 = new constructor_overloading("Ayunokuji",18,"Class D");
        
        x.display();
        x1.display();
        x2.display();
        x3.display();
    }
}
