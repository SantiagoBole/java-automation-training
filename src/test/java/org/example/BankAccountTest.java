package org.example;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BankAccountTest {
    private BankAccount account;

    @BeforeMethod
    public void setUp() {
        account = new BankAccount("John Doe", 100.0);
    }

    @Test
    public void testStandardWithdrawal() {
        account.withdraw(30.0);
        Assert.assertEquals(account.getBalance(), 70.0, 0.001);
    }

    @Test
    public void testOverdrawProtection() {
        Assert.assertThrows(IllegalArgumentException.class, () -> account.withdraw(150.0));
        Assert.assertEquals(account.getBalance(), 100.0, 0.001, "Balance should not change after a failed withdrawal");
    }

    @Test
    public void testNegativeWithdrawal() {
        Assert.assertThrows(IllegalArgumentException.class, () -> account.withdraw(-50.0));
        Assert.assertEquals(account.getBalance(), 100.0, 0.001, "Balance should not change after a negative withdrawal");
    }
}
