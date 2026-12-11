public class Account{



    private String accountNumber;
    private String password;
    private int balance;

    public Account (String accountNumber, String password){
            this.accountNumber = accountNumber;
            this.password = password;
            this.balance = 0;
    }


    public String getAccountNumber(){
        return accountNumber;
    }


    public int getBalance() {
        return balance;
    }

    public void deposit(int amount){
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero");
        }
        balance += amount;
    }


    public void withdraw(int amount){
        if (amount <= 0){
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero");
        }
        if (amount > balance){
            throw new IllegalArgumentException("Insufficient balance");
        }
        balance -= amount;
    }

    public boolean checkPassword(String password){
        return this.password.equals(password);
    }


    public void transferTo(Account recipient, int amount){
        if (recipient == null) {
            throw new IllegalArgumentException("Recipient cannot be null");
        }
        withdraw(amount);
        recipient.deposit(amount);
        
    }
}
