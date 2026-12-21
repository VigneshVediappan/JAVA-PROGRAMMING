class bank{
    private double balance;
    
    public void deposit(double amt){
        if(amt > 0){
            balance = balance + amt;
            System.out.println("Amount Deposited : "+amt);
        }else{
            System.out.println("Invalid deposit..");
        }
    }
    public void withdraw(double amt){
        if(amt > 0 && amt <= balance){
            balance = balance - amt;
            System.out.println("Amount Withdrawed : "+amt);
        }else{
            System.out.println("Insufficient balance..");
        }
    }
    public void checkBalance(){
        System.out.println("Balance : "+ balance);
    }
}
public class private_Class {
    public static void main(String[] args){
        bank a = new bank();
        a.deposit(50000);
        a.withdraw(43520);
        a.checkBalance();
    }
}