package org.example;

public interface Packable {
    public double calcPricePackage();

    public default void getInfoPackage(){
        double price = calcPricePackage();
        System.out.println("Упаковка стоимостью " + price + "рублей" );
    }
}
