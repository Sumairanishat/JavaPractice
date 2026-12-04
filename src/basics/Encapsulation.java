package basics;
class BankAccount{
    private String accountHolder;
    private long accountNumber;
    private double  balance;
    BankAccount(String accountHolder, long accountNumber, double balance){
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    void getData(){
        System.out.println("account holder " +accountHolder + "account number " + accountNumber + "balance " + balance);
    }
    double deposit(double amount){
        return balance += amount;
    }
    double withdraw(double amount){
        return balance -= amount;
    }
    void displayDetilas(){
        System.out.println("Account holder " +accountHolder + "account number " + accountNumber);
    }
}
public class Encapsulation {
    public static void main(String[] args) {
        BankAccount acc1 = new  BankAccount("Tommy",1000,0.01);
        System.out.println(acc1);
        acc1.getData();
        acc1.displayDetilas();

    }
}
