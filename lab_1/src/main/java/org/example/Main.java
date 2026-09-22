package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MathOperations math = new MathOperations();

        //1 пункт
        int x = 7, y = 2;
        System.out.println("Сумма: " + math.add(x, y));
        System.out.println("Разность: " + math.subtrack(x, y));
        System.out.println("Произведение: " + math.multiply(x, y));
        System.out.println("Частное: " + math.divide(x, y));

        //2 пункт
        System.out.println("Макс_1: " + math.findMax(1, 10));
        System.out.println("Макс_2: " + math.findMax(77, -1));

        //3 пункт
        int side = 5;
        System.out.println("Площадь: " + math.squareArea(side));
        System.out.println("Периметр: " + math.squarePerimeter(side));

        //4 пункт
        System.out.println("Гипотенуза_1: " + math.findHypotenuse(3, 4));
        System.out.println("Гипотенуза_2: " + math.findHypotenuse(5, 12));

        //5 пункт
        System.out.println("Процент: " + math.calculatePercentage(25, 200));

        // 2 часть

        BankAccount account_1 = new BankAccount("Софья",0);
        BankAccount account_2 = new BankAccount("Андрей",0);

        account_2.deposit(-300_000);
        account_2.withdraw(100_000);

        account_1.deposit(140_000);
        account_1.withdraw(20_000);

        System.out.println(
                "Владелец: " + account_1.getOwner()
                + ", Баланс: " + account_1.getBalance()
                + ", Богатый счет: " + account_1.isRich()
        );
        System.out.println(
                "Владелец: " + account_2.getOwner()
                + ", Баланс: " + account_2.getBalance()
                + ", Богатый счет: " + account_2.isRich()
        );
    }
}
