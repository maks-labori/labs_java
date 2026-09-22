package org.example;

public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public String getOwner() {
        return owner;
    }
    public void deposit(double amount){
        if(amount < 0){
            System.out.println("Не получилось пополнить счет");
            return ;}
        this.balance += amount;
    }
    public void withdraw(double amount){
        if(this.balance < amount || amount < 0){
            System.out.println("Не получилось снять со счета");
            return ;}
        this.balance -= amount;
    }
    public boolean isRich(){
        return (this.balance > 100_000);
    }
}
