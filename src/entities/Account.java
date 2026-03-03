package entities;

public class Account {
    private int accountNumber;
    private String accountHolder;
    private double balance;
    private double initialDeposit;
    private double withdrawalFee = 5.00;

    public Account(int accountNumber, String accountHolder, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialDeposit;
    }

    public Account(int accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.initialDeposit = 0.0;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void setInitialDeposit(double initialDeposit) {
        this.balance = initialDeposit;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public void deposit(double deposit) {
        this.balance += deposit;
    }

    public void withdrawal(double withdrawal){
        this.balance -= withdrawal + this.withdrawalFee;
    }

    public void transfer(double amount, Account destinationAccount) {
        if (this.balance > amount) {
            this.balance -= amount;
            destinationAccount.deposit(amount);
        }
    }

    public void getAccountInformation() {
        System.out.printf("Account %d, Holder: %s, Balance: $ %.2f %n", this.getAccountNumber(), this.getAccountHolder(), this.getBalance());
    }
}
