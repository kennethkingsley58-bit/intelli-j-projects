import exceptions.AccountNotFoundException;
import exceptions.WrongPinException;
import org.junit.jupiter.api.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class BankTest{

    @Test
    public void testThatYouCanAddAccount(){
        Bank bank = new Bank();
        Account account = new Account("8121412834", "085213");
        bank.addAccount(account);
        assertEquals(1, bank.getNumberOfAccounts());
    }

    @Test
    public void testThatWeCanGetNumberOfAccounts(){
        Bank bank = new Bank();
        bank.addAccount(new Account("8121412834", "085213"));
        bank.addAccount(new Account("9165144402", "085213"));
        assertEquals(2, bank.getNumberOfAccounts());
    }

    @Test
    public void testThatWeCanLocateAccount() throws AccountNotFoundException{
        Bank bank = new Bank();
        Account account = new Account("8121412834", "085213");
        bank.addAccount(account);
        Account foundAccount = bank.findAccount("8121412834");
        assertEquals(account, foundAccount);
    }

    @Test
    public void testThatWeCouldNotFindAccount(){
        Bank bank = new Bank();
        assertThrows(AccountNotFoundException.class, () ->{
            bank.findAccount("0073088793");
        });
    }

    @Test
    public void testThatWeCanVerifyAccount() throws AccountNotFoundException, WrongPinException{
        Bank bank = new Bank();
        Account account = new Account ("0073088793", "085213");
        bank.addAccount(account);
        Account verifiedAccount = bank.verifyAccount("0073088793", "085213");
        assertEquals(account, verifiedAccount);
    }

    @Test
    public void testThatWeCannotVerifyAccountWithWrongPassword(){
        Bank bank = new Bank();
        Account account = new Account ("8121412834", "085213");
        bank.addAccount(account);
        assertThrows(WrongPinException.class, () ->{ bank.verifyAccount("8121412834", "09753");
        });
    }

    @Test
    public void testThatVerifyAccountCantBeFound(){
        Bank bank = new Bank();
        assertThrows(AccountNotFoundException.class, () -> {
            bank.verifyAccount("9165144402", "085213");
        });
    }

    @Test
    public void testThatWeCanRemoveAccount()throws AccountNotFoundException{
        Bank bank = new Bank();
        Account account = new Account("8121412834", "085213");
        bank.addAccount(account);
        bank.removeAccount("8121412834");
        assertEquals(0, bank.getNumberOfAccounts());
    }

    @Test
    public void testThatWeCannotRemoveAccountThatDoesNotExist(){
        Bank bank = new Bank();
        assertThrows(AccountNotFoundException.class, () -> {
            bank.removeAccount("07031038346");
        });
    }

    @Test
    public void testThatRemovingOneAccountDoesNotRemoveOthers()throws AccountNotFoundException {
        Bank bank = new Bank();
        Account firstAccount = new Account("8121412834", "085213");
        Account secondAccount = new Account("9165144402", "123456");
        bank.addAccount(firstAccount);
        bank.addAccount(secondAccount);
        bank.removeAccount("8121412834");
        assertEquals(1, bank.getNumberOfAccounts());
        assertEquals(secondAccount, bank.findAccount("9165144402"));
    }
}

