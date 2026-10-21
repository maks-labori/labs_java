package org.example;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Tarasenko M.O., group 3825B1PRpp2");
        Dish steak = new HotDish("Стейк", 300, "при 65 градусах");
        Dish mors = new Drink("Морс", 400, "объем 400 мл");
        Dish cheesecake = new Dessert("Чизкейк", 150, "");
        Cutlery cutlery = new Cutlery(3);


        Dish[] dishes = {steak, mors, cheesecake};

        System.out.println("1) " + steak.calcPrice());
        System.out.println("2) " + mors.calcPrice());
        System.out.println("3) " + cheesecake.calcPrice());
        System.out.print("4) "); steak.getInfoDish();
        System.out.print("5) "); mors.getInfoDish();
        double totalDishesCost = 0.0;
        for (Dish d : dishes) {
            totalDishesCost += d.calcPrice();
        }
        System.out.println("6) " + totalDishesCost);

        Arrays.sort(dishes);
        System.out.println("7) " + Arrays.toString(dishes));

        Packable[] itemsToPack = {
                (Packable) steak,
                (Packable) mors,
                cutlery
        };

        double totalPackagePrice = 0;
        for (Packable item : itemsToPack) {
            totalPackagePrice += item.calcPricePackage();
        }
        System.out.println("8) " + totalPackagePrice);

        System.out.println("9) Приборы Набор (" + cutlery.getCount() + " шт.): " + cutlery.calcPricePackage() + " руб.");

        double packagePrice = ((Packable) steak).calcPricePackage() + ((Packable) mors).calcPricePackage();
        System.out.println("10) Упаковка: " + packagePrice + " руб.");

        System.out.println("11) " + (steak.calcPrice() > mors.calcPrice()));
        System.out.println("12) " + (cheesecake.calcPrice() > steak.calcPrice()));
        System.out.println("13) " + dishes[0].getName() + "/" + dishes[0].calcPrice());
        System.out.println("14) " + dishes[0].compareTo(dishes[1]));
    }
}
