package org.example;

public class HotDish extends Dish implements Packable {
    public HotDish(String name,double weight,String description){
        super(name,weight,description);
    }
    @Override
    public double calcPrice() {
        return (1.5 * getWeight() + 80);
    }

    @Override
    public double calcPricePackage() {
        return (40.0 + 0.25*getWeight());
    }
}
