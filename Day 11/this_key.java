class this_key{  
    String name;
    int age;
    
    this_key(String name, int age){
        this.name = name;
        this.age = age;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
    public static void main(String[] args){
    this_key a = new this_key("Kaneki",18);
    a.display();
    }
}