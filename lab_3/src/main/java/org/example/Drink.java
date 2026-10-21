package org.example;

public class Drink extends Dish implements Packable {
    public Drink(String name,double weight,String description){
        super(name,weight,description);
    }
    @Override
    public double calcPrice() {
        return (0.25*this.getWeight());
    }

    @Override
    public double calcPricePackage() {
        return 25.0;
    }
}
