package org.example;

import java.util.Comparator;

public class GoodSupplierComparator implements Comparator<Good> {
    @Override
    public int compare(Good o1, Good o2) {
        return o1.getSupplier().compareTo(o2.getSupplier());
    }
}
