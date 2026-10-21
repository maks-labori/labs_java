package org.example;

import javax.security.auth.login.LoginException;

public class Cutlery implements Packable {
    private int count_cutlery;
    public Cutlery(int count_cutlery) {
        this.count_cutlery = count_cutlery;
    }
    public int getCount(){
        return count_cutlery;
    }
    @Override
    public double calcPricePackage() {
        return 15*count_cutlery;
    }
    @Override
    public void getInfoPackage(){
        double price = calcPricePackage();
        System.out.println("Набор приборов, стоимостью " + price + " рублей");
    }
}
