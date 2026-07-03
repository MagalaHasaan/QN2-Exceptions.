/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package insufficientfundsexception;

import javax.lang.model.SourceVersion;

/**
 *
 * @author HP CORE 5 2025
 */
public class InsufficientFundsException {

    public static void main(String[] args) {
        System.out.println("Hello World!");
    }

    @Override
    public SourceVersion getSupportedSourceVersion() {
        return SourceVersion.latest();
    }
}
// Custom Checked exception
class InsufficientFundsException extends Exception {

public InsufficientFundsException(String message) {

super(message);

}

}

// Class to demonstrate the withdraw method

class PaymentSystem {

private double balance;

public PaymentSystem(double initialBalance) {

this.balance = initialBalance;

}

// Method that declares and throws the checked exception

public void withdraw(double amount) throws InsufficientFundsException {

if (amount > balance) {

throw new InsufficientFundsException("Insufficient funds. Available balance: " + balance);

}

balance -= amount;

System.out.println("Withdrawal successful. New balance: " + balance);

}

public double getBalance() {

return balance;

}

}
