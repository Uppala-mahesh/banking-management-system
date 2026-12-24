package bankingmanagementsystem;

import bankingmanagementsystem.exceptions.InsufficientFundsException;
import bankingmanagementsystem.exceptions.InvalidAmountException;
import java.io.Serializable;
import java.math.BigDecimal;

public class Account implements IAccount, Serializable {
    private static final long serialVersionUID = 1L;
    private String accountId;
    private BigDecimal balance;
    private String accountType;  // <-- Missing getter caused error
    private BigDecimal minBalance;

    public Account(String accountId, String accountType, double minBalance) {
        this.accountId = accountId;
        this.accountType = accountType;
        this.minBalance = BigDecimal.valueOf(minBalance);
        this.balance = BigDecimal.ZERO;
    }

    @Override
    public synchronized void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be positive.");
        }
        balance = balance.add(BigDecimal.valueOf(amount));
    }

    @Override
    public synchronized void withdraw(double amount) throws InvalidAmountException, InsufficientFundsException {
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be positive.");
        }
        BigDecimal withdrawalAmount = BigDecimal.valueOf(amount);
        if (balance.subtract(withdrawalAmount).compareTo(minBalance) < 0) {
            throw new InsufficientFundsException("Insufficient balance. Minimum balance of " + minBalance.doubleValue() + " must be maintained.");
        }
        balance = balance.subtract(withdrawalAmount);
    }

    @Override
    public double getBalance() {
        return balance.doubleValue();
    }

    public String getAccountId() {
        return accountId;
    }

    // --- NEW Getter to fix AdminDashboard error ---
    public String getAccountType() {
        return accountType;
    }

    public double getMinBalance() {
        return minBalance.doubleValue();
    }

    @Override
    public String toString() {
        return String.format(
                "Account Details:\n" +
                "  Account Number: %s\n" +
                "  Account Type: %s\n" +
                "  Balance: %.2f\n" +
                "  Minimum Balance Required: %.2f",
                accountId, accountType, balance.doubleValue(), minBalance.doubleValue()
        );
    }
}
