package org.example;

//Базовый класс Dish сделан абстрактным,потому что объединяет общее состояние наследников
//Сам по себе объект блюда (без конкретного наименование) невозможно представить

//Packable вынесено в контракт,потому что отвечает на вопрос "Каким свойством обладает объект?"
//Это позволяет добавлять свойство классу,не дописывая однообразные методы внутри него

public abstract class Dish implements Comparable<Dish> {
    private double weight;
    private String description;
    private String name;
    public Dish(String name,double weight,String description){
        this.weight = weight;
        this.description = description;
        this.name = name;
    }
    public double getWeight() {
        return weight;
    }
    public String getDescription(){
        return description;
    }
    public String getName(){
        return name;
    }
    @Override
    public int compareTo(Dish other){
        return Double.compare(this.calcPrice(),other.calcPrice());
    }
    @Override
    public String toString(){
        return (this.name + "/" + this.calcPrice());
    }
    public abstract double calcPrice();
    public void getInfoDish(){
        double price = calcPrice();
        if(description.isEmpty()){
            System.out.println("Блюдо весом: " + weight + " грамм. Стоимостью: " + price + " рублей");

        }else {
            System.out.println(name + " весом: " + weight + " грамм. C параметрами: " + description + ". Стоимостью: " + price + " рублей");
        }
    }
}
