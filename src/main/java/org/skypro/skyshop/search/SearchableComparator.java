package org.skypro.skyshop.search;

import java.util.Comparator;

public class SearchableComparator implements Comparator<Searchable> {
    @Override
    public int compare(Searchable s1, Searchable s2) {
        String n1 = s1.getStringRepresentation();
        String n2 = s2.getStringRepresentation();
        int cmp = Integer.compare(n2.length(), n1.length());
        if (cmp != 0) return cmp;
        return n1.compareTo(n2);
    }
}
