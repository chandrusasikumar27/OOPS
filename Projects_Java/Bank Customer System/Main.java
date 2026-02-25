import java.util.Scanner;

class BankAccount {
    // private data members
    private String accountHolderName;
    private String bankName;
    private String accountNumber;
    private String ifscCode;
    private double balance;

    // setter methods
    public void setAccountHolderName(String name) {
        accountHolderName = name;
    }

    public void setBankName(String bank) {
        bankName = bank;
    }

    public void setAccountNumber(String accNo) {
        accountNumber = accNo;
    }

    public void setIfscCode(String ifsc) {
        ifscCode = ifsc;
    }

    public void setBalance(double bal) {
        balance = bal;
    }

    // getter methods
    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getBankName() {
        return bankName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public double getBalance() {
        return balance;
    }

    // display method
    public void displayDetails() {
        System.out.println("\n--- Bank Account Details ---");
        System.out.println("Account Holder : " + accountHolderName);
        System.out.println("Bank Name      : " + bankName);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("IFSC Code      : " + ifscCode);
        System.out.println("Balance        : " + balance);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount b = new BankAccount();

        System.out.print("Enter Account Holder Name: ");
        b.setAccountHolderName(sc.nextLine());

        System.out.print("Enter Bank Name: ");
        b.setBankName(sc.nextLine());

        System.out.print("Enter Account Number: ");
        b.setAccountNumber(sc.nextLine());

        System.out.print("Enter IFSC Code: ");
        b.setIfscCode(sc.nextLine());

        System.out.print("Enter Balance: ");
        b.setBalance(sc.nextDouble());

        b.displayDetails();
    }
}

