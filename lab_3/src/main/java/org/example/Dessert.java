package org.example;

public class Dessert extends Dish {
    public Dessert(String name,double weight,String description){
        super(name,weight,description);
    }
    @Override
    public double calcPrice() {
        return (2.5*getWeight());
    }

}
