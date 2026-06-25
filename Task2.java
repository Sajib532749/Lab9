class BankAccount {

    
    private String accountHolder;
    private int accountNumber;
    private double balance;

    
    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    
    public String getAccountHolder() {
        return accountHolder;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

  
    public void showAccountInfo() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: $" + balance);
    }
}

public class Main {
    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        
        account.setAccountHolder("John Doe");
        account.setAccountNumber(1001);
        account.setBalance(5000.75);

        
        account.showAccountInfo();
    }
}
