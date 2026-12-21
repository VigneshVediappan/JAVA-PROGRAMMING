class default_constructor{  
    String name;
    int age;
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
    public static void main(String[] args){
    default_constructor a = new default_constructor();
    a.display();
    }
}