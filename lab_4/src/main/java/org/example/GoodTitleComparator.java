package org.example;

import java.util.Comparator;

public class GoodTitleComparator implements Comparator<Good> {
    @Override
    public int compare(Good o1, Good o2) {
        return o1.getTitle().compareTo(o2.getTitle());
    }
}
