public class string1 {
    public static void main(String[] args){
        String a = "Hello";
        String a1 = a.concat(" World");
        
        System.out.println(a1);
        System.out.println(a1.length());
        System.out.println(a1.charAt(0));
        
        String s1 = "java";
        String s2 = "abc";
        String s3 = "java";
        String s4 = new String("java");
        String s5 = new String("python");
        String s6 = new String("JAVA");
        
        System.out.println(s1==s2);
        System.out.println(s1 == s3);
        System.out.println(s1.equals(s2));
        System.out.println(s1.equals(s3));
        System.out.println(s1.equalsIgnoreCase(s6));
        
        int n1 = 10;
        String n2 = "22";
        System.out.println(n1+n2);
    }
}