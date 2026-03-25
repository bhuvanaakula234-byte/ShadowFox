import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BankAccountTest {

    @Test
    void testDeposit() {
        BankAccount acc = new BankAccount("Test", 100);
        acc.deposit(50);
        assertEquals(150, acc.getBalance());
    }

    @Test
    void testWithdraw() {
        BankAccount acc = new BankAccount("Test", 200);
        acc.withdraw(50);
        assertEquals(150, acc.getBalance());
    }

    @Test
    void testInsufficientBalance() {
        BankAccount acc = new BankAccount("Test", 100);
        assertThrows(IllegalArgumentException.class, () -> {
            acc.withdraw(200);
        });
    }

    @Test
    void testTransactionHistory() {
        BankAccount acc = new BankAccount("Test", 100);
        acc.deposit(50);
        acc.withdraw(30);
        assertEquals(3, acc.getTransactionHistory().size());
    }
}