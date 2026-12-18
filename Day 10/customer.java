public class customer {
    String name;
    long acc_no;
    long phone_no;
    String address;
    void details(){
        System.out.println("Name : " + name);
        System.out.println("Account : No :" + acc_no);
        System.out.println("Phone : No : " + phone_no);
        System.out.println("Address : " + address);
    }
    public static void main(String[] args){
        customer a = new customer();
        a.name = "Zoro";
        a.acc_no = 42453543455L;
        a.phone_no = 65563578945L;
        a.address = "West Blue";
        a.details();
    }
}