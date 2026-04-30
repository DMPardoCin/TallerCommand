package Elements;

import java.util.Scanner;

public class BankAccount {
    private float balance;
    private String bankId;
    private Scanner scanner;
    private float operationMoney;

    public BankAccount() {
        this.balance=0;
        scanner=new Scanner(System.in);
    }

    public void withdraw() {
        System.out.println("How many money do you want to withdraw? ");
        operationMoney = scanner.nextFloat();
        setBalance(balance - operationMoney);
        System.out.println("Operation finished");
    }

    public void deposit() {
        System.out.println("How many money do you want to deposit? ");
        operationMoney=scanner.nextFloat();
        setBalance(balance+operationMoney);
        System.out.println("Operation finished");
    }

    public void check() {
        System.out.println("The balance of the account"+bankId+" is: "
        +balance);
    }

    public void transfer() {
        System.out.println("What account wil receive the money?");
        scanner.nextLine();
        String receiveId=scanner.nextLine();
        System.out.println("How many money do you will transfer?");
        operationMoney=scanner.nextFloat();
        scanner.nextLine();
        System.out.println(operationMoney+" was sended to account: "+receiveId);
        setBalance(balance - operationMoney);
    }

    public void cancelWithdraw(){
        System.out.println("please return the money ");
        setBalance(balance+operationMoney);
        System.out.println("operation cancelled");

    }

    public void cancelDeposit(){
        System.out.println("returning money...");
        setBalance(balance-operationMoney);
    }

    public void cancelTransfer(){
        System.out.println("cancelling transfer");
        setBalance(balance+operationMoney);
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public String getBankId() {
        return bankId;
    }

    public void setBankId(String bankId) {
        this.bankId = bankId;
    }
}
