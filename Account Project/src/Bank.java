import exceptions.AccountNotFoundException;
import exceptions.WrongPinException;
import java.util.Iterator;

import java.util.ArrayList;

public class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();

    public void addAccount(Account account){
        accounts.add(account);
    }

    public int getNumberOfAccounts(){
        return accounts.size();
    }

    public Account findAccount(String accountNumber) throws AccountNotFoundException{
        for(Account account : accounts){
            if(account.getAccountNumber().equals(accountNumber)){
                return account;
            }
        }
        throw new AccountNotFoundException("Account not founnd");
    }

    public Account verifyAccount(String accountNumber, String password) throws AccountNotFoundException, WrongPinException {
        Account account = findAccount(accountNumber);
        if(!account.checkPassword(password)){
            throw new WrongPinException("Incorrect Pin oh nwokem");
        }
            return account;
    }

    public void removeAccount(String accountNumber) throws AccountNotFoundException{
        Account account = findAccount(accountNumber);
        accounts.remove(account);
    }

}
