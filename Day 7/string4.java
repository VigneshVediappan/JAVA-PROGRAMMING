public class string4 {
    public static void main(String[] args){
        String a = " Java Programming ";
        
        System.out.println(a.contains("Java"));
        System.out.println(a.indexOf('a'));
        System.out.println(a.lastIndexOf('a'));
        System.out.println(a.startsWith(" Java"));
        System.out.println(a.endsWith("Programming "));
        
        String  a1 = " Java java program Java ";
        String x1 = a1.replace(" Java"," Python");
        String x2 = a1.replaceFirst(" Java"," Python");
        String x3 = a1.replaceAll(" Java"," Python");
        
        System.out.println(x1);
        System.out.println(x2);
        System.out.println(x3);
        
    }
}