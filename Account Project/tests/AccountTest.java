import exceptions.InsufficientBalanceException;
import exceptions.InvalidAmountException;
import org.junit.Test;

import static org.junit.Assert.*;

public class AccountTest{


    @Test
    public void testTHatTheAccountIsCreated(){
        Account acc = new Account("0073088793", "085213");

                assertFalse(acc == null);
    }

    @Test
    public void testThatAccountCanHaveAccountNumber(){
        Account acc = new Account("0073088793", "085213");

        assertEquals("0073088793", acc.getAccountNumber());

    }

    @Test

    public void testThatAccountStartsWithZeroBalance(){
        Account acc = new Account("0073088792", "085213");

        assertEquals(0, acc.getBalance());
    }

    @Test

    public void testThatAccountCanDepositMoney() throws InvalidAmountException {
        Account acc = new Account("0073088793", "085213");

        acc.deposit(5000);

        assertEquals(5000, acc.getBalance());

    }


    @Test
    public void testThatAccountCanDepositMoneyMultipleTimes() throws InvalidAmountException {
        Account acc = new Account("0073088793", "085213");

        acc.deposit(5000);
        acc.deposit(5000);

        assertEquals(10000, acc.getBalance());

    }

    @Test
    public void testThatAccountCannotAcceptInvalidDeposits() {
        Account account = new Account("0073088793", "085213");

        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-5000));
    }

    @Test
    public void testThtTheAccountCanWithdrawMoney() throws InvalidAmountException, InsufficientBalanceException {
        Account acc = new Account("0073088793", "085213");

        acc.deposit(10000);
        acc.withdraw(5000);

        assertEquals(5000, acc.getBalance());
    }

    @Test
    public void testThatAccountCannotWithdrawInvalidAmount() throws InvalidAmountException {
        Account acc = new Account("0073088793", "085213");


        acc.deposit(5000);

        assertThrows(IllegalArgumentException.class, () -> acc.withdraw(0));
        assertThrows(IllegalArgumentException.class, () -> acc.withdraw(-2000));
        assertThrows(IllegalArgumentException.class, () -> acc.withdraw(6000));

        assertEquals(5000, acc.getBalance());
    }

    @Test
    public void testThatAccountCanCheckPassword() {
        Account acc = new Account("0073088793", "085213");

        assertTrue(acc.checkPassword("085213"));
        assertFalse(acc.checkPassword("wrong123"));
    }


    @Test
    public void testThatAccountCanTransferMoney() throws InvalidAmountException, InsufficientBalanceException {
        Account sender = new Account("0073088793", "085213");
        Account receiver = new Account("0987654321", "332456");

        sender.deposit(10000);

        sender.transferTo(receiver, 3000);

        assertEquals(7000, sender.getBalance());
        assertEquals(3000, receiver.getBalance());
    }



}
