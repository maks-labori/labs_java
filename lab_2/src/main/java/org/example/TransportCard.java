package org.example;

public class TransportCard {
    private String owner;
    private int balance;
    private int trips;
    private int spent;
    public TransportCard(){}
    public TransportCard(String owner,int balance){
        this.owner = owner;
        if(balance > 0){
            this.balance = balance;
        }
    }
    public TransportCard(TransportCard other){
        this.owner = other.owner;
        this.balance = other.balance;
        this.trips = other.trips;
        this.spent = other.spent;
    }
    public String getOwner(){
        return owner;
    }
    public int getBalance(){
        return balance;
    }
    public int getTrips(){
        return trips;
    }
    public int getSpent(){
        return spent;
    }
    public void topUp(int amount){
        if(amount > 0){
            this.balance += amount;
        }
    }
    public boolean pay(int fare){
        if(fare <= 0 || fare > this.balance){return false;}
        this.balance -= fare;
        this.spent += fare;
        this.trips +=1;
        return true;
    }
    public boolean isPremium(){
        return (this.balance >= 500);
    }
    public int getAverageFare(){
        if(this.trips == 0){return 0;}
        return (this.spent / this.trips);
    }
    // getAverageFare возвращает int потому что в сигнатуре функции мы это указали
    // и во время деления дробная часть отбрасывается,выполняя деление нацело интов
    // можно поменять сигнатуру и сделать возвращаемый тип double,а также обязательно привести
    //возвращаемое значение (double)this.spent/this.trips
    public boolean TransferTo(TransportCard other,int amount){
        if(this == other || amount > this.balance){return false;}
        this.balance -= amount;
        other.balance += amount;
        return true;
    }
}
