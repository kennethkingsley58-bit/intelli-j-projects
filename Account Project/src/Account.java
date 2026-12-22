import exceptions.InvalidAmountException;
import exceptions.InsufficientBalanceException;
import exceptions.WrongPinException;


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

    public void deposit(int amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than zero");
        }
        balance += amount;
    }


    public void withdraw(int amount)throws InvalidAmountException, InsufficientBalanceException {
        if (amount <= 0){
            throw new InvalidAmountException("Withdrawal amount must be greater than zero");
        }
        if (amount > balance){
            throw new InsufficientBalanceException("Insufficient Funds");
        }
        balance -= amount;
    }

    public boolean checkPassword(String password){
        return this.password.equals(password);
    }




    public void transferTo(Account recipient, int amount) throws InvalidAmountException, InsufficientBalanceException {
        if (recipient == null) {
            throw new IllegalArgumentException("Recipient cannot be null");
        }
        withdraw(amount);
        recipient.deposit(amount);
        
    }
}
