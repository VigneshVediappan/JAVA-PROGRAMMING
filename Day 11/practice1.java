class anime{
    String name;
    String character;
    int age; 
    anime(String name,String character,int age){
        this.name = name;
        this.character = character;
        this.age = age;
    }
    void display(){
        System.out.println("Anime Name : "+name);
        System.out.println("Anime Character : "+character);
        System.out.println("Age : "+age);
    }
}
public class practice1{
    public static void main(String[] args){
        anime a = new anime("Tokyo Ghoul","Kaneki Ken",19);
        a.display();
    }
}