package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        GoodPriceComparator priceComparator = new GoodPriceComparator();
        GoodSupplierComparator supplierComparator = new GoodSupplierComparator();
        GoodTitleComparator titleComparator = new GoodTitleComparator();
        Comparator<Good> fullComparator = priceComparator.thenComparing(supplierComparator).thenComparing(titleComparator);

        System.out.println("Tarasenko Maxim , prpp2");
        List<Good> goodList = new ArrayList<>();
        goodList.add(new Good("Периферия", "Logitech", "Мышь M330", 1890));
        goodList.add(new Good("Накопители", "Samsung", "SSD 980 500GB", 4590));
        goodList.add(new Good("Периферия", "Logitech", "Клавиатура K380", 1890));
        goodList.add(new Good("Кабели", "Ugreen", "Кабель USB-C 1 м", 490));
        goodList.add(new Good("Накопители", "Samsung", "SSD 980 500GB", 4590));
        goodList.add(new Good("Мониторы", "LG", "Монитор 24MP60", 11900));
        goodList.add(new Good("Кабели", "Ugreen", "Хаб USB 4 порта", 1890));
        goodList.add(new Good("Периферия", "Logitech", "Мышь M330", 1890));
        goodList.add(new Good("Накопители", "Kingston", "Флешка DT50 64GB", 790));
        goodList.add(new Good("Мониторы", "LG", "Монитор 27QN880", 24900));

        System.out.println("1) Строк в накладной: " + goodList.size());
        Set<Good> goodSet = new LinkedHashSet<>(goodList);
        System.out.println("2) Уникальных позиций: " + goodSet.size() + "; повторов отброшено: " + (goodList.size() - goodSet.size()));
        Map<String, List<Good>> goodMap = new TreeMap<>();
        for(Good good : goodSet){
            List<Good> group = goodMap.get(good.getCategory());
            if(group == null){
                group = new ArrayList<>();
                goodMap.put(good.getCategory(),group);
            }
            group.add(good);
        }
        System.out.println("3) Категорий: " + goodMap.size());
        for(Map.Entry<String,List<Good>> pair : goodMap.entrySet()){
            List<String> titles = new ArrayList<>();
            for(Good good: pair.getValue()){
                titles.add(good.getTitle());
            }
            String totalStr = String.join(", ",titles);
            System.out.println(pair.getKey() + " (" + pair.getValue().size() + "): " + totalStr);
        }
        System.out.println("4) Прайс-лист:");
        List<Good> list = new ArrayList<>(goodSet);
        list.sort(fullComparator);
        for(Good good : list){
            System.out.println(good.getPrice() + " " + good);
        }
        Good lowPrice = Collections.min(list,fullComparator);
        Good highPrice = Collections.max(list,fullComparator);
        System.out.println("5) Самая дешёвая: " + lowPrice + " (" + lowPrice.getPrice() + ")");
        System.out.println("Самая дорогая: " + highPrice + " (" + highPrice.getPrice() + ")");

        List<String> listSuppliers = new ArrayList<>();
        for(Good good : goodSet){
            listSuppliers.add(good.getSupplier());
        }
        System.out.println("6) Позиций Logitech: " + Collections.frequency(listSuppliers,"Logitech"));
        List<Good> unmodList = Collections.unmodifiableList(list);
        try {
            unmodList.add(new Good("Мониторы","Ardor","INFINITY PRO AQ27H1 27inch",16600));
        }catch (Exception e){
            System.out.println("7) Попытка добавить в защищённый список: " + e.getClass().getSimpleName());
        }
        int listSize = list.size();
        list.removeIf(good -> good.getPrice() < 1000);
        System.out.println("8) Дешевле 1000 руб. — убрано: " + (listSize-list.size()) + "; осталось: " + list.size());
        Map<String,Integer> mapSupplier = new TreeMap<>();
        for(Good good : list){
            mapSupplier.merge(good.getSupplier(),1,Integer::sum);
        }
        System.out.println("9) Осталось по поставщикам: " + mapSupplier);
    }
}
