package org.example;

import java.util.Comparator;

public class GoodPriceComparator implements Comparator<Good> {
    @Override
    public int compare(Good o1, Good o2) {
        return Integer.compare(o1.getPrice(),o2.getPrice());
    }
}
