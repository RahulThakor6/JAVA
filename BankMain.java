
class BankAccount {
    String accountNumber;
    String accountHolderName;
    double balance;


    void openAccount(String accNo, String name, double bal) {
        accountNumber = accNo;
        accountHolderName = name;
        balance = bal;
    }


    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }


    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }


    void checkBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }
}


class SavingAccount extends BankAccount {
    double interestRate = 5; 
    void calculateInterest() {
        double interest = (balance * interestRate) / 100;
        System.out.println("Interest: " + interest);
    }
}


class FixedDepositAccount extends BankAccount {
    double rate = 7; // 7%
    int time = 2; // years

    void maturityAmount() {
        double maturity = balance + (balance * rate * time) / 100;
        System.out.println("Maturity Amount: " + maturity);
    }
}


public class BankMain {
    public static void main(String[] args) {

       
        SavingAccount sa = new SavingAccount();
        sa.openAccount("SA101", "Rahul", 10000);
        sa.deposit(2000);
        sa.withdraw(3000);
        sa.checkBalance();
        sa.calculateInterest();

        System.out.println("----------------------");
	

        FixedDepositAccount fd = new FixedDepositAccount();
        fd.openAccount("FD201", "Shivank", 50000);
        fd.checkBalance();
        fd.maturityAmount();
    	System.out.println("240390107057");
	}
}