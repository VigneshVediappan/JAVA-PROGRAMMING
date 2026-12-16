public class stringBuffer{
    public static void main(String[] args) {
        StringBuilder sc = new StringBuilder("azxxzy");
        int i = 0;
        while (i < sc.length() - 1) {
            if (sc.charAt(i) == sc.charAt(i + 1)) {
                sc.delete(i, i + 2);
                if (i > 0) {
                    i--;
                }
            }else {
                i++;
            }
        }
        System.out.println(sc);
    }
}