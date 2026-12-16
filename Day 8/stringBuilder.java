public class stringBuilder{
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("Hello ");
        
        sb.append("World ");
        System.out.println(sb);
        
        sb.insert(0,"Hii ");
        System.out.println(sb);
        
        sb.delete(0,4);
        System.out.println(sb);
        
        sb.replace(0,5,"hii");
        System.out.println(sb);
        
        sb.deleteCharAt(2);
        System.out.println(sb);
        
        int a = sb.length();
        System.out.println(a);
        
        char b = sb.charAt(3);
        System.out.println(b);
        
        int c = sb.capacity();
        System.out.println(c);
        
        sb.setCharAt(0,'H');
        System.out.println(sb);
        
        sb.reverse();
        System.out.println(sb);
    }
}