package com.example.androidversions;

import java.text.Collator;
import java.util.*;

final class Catalog {
    static List<AndroidVersion> versions(int order) {
        List<AndroidVersion> items = Arrays.asList(
            new AndroidVersion(R.drawable.donut, "Donut", "1.6"),
            new AndroidVersion(R.drawable.eclair, "Éclair", "2.0 – 2.1"),
            new AndroidVersion(R.drawable.froyo, "Froyo", "2.2 – 2.2.3"),
            new AndroidVersion(R.drawable.gingerbread, "Gingerbread", "2.3 – 2.3.7"),
            new AndroidVersion(R.drawable.honeycomb, "Honeycomb", "3.0 – 3.2.6"),
            new AndroidVersion(R.drawable.sandwich, "Ice Cream Sandwich", "4.0 – 4.0.4"),
            new AndroidVersion(R.drawable.jelly, "Jelly Bean", "4.1 – 4.3.1"),
            new AndroidVersion(R.drawable.kitkat, "KitKat", "4.4 – 4.4.4"),
            new AndroidVersion(R.drawable.lollipop, "Lollipop", "5.0 – 5.1.1"),
            new AndroidVersion(R.drawable.marshmallow, "Marshmallow", "6.0 – 6.0.1"),
            new AndroidVersion(R.drawable.nougat, "Nougat", "7.0 – 7.1.2"),
            new AndroidVersion(R.drawable.oreo, "Oreo", "8.0 – 8.1")
        );
        // The source list is already chronological.
        if (order == 1) {
            Collections.reverse(items);
        } else if (order == 2) {
            Collator names = Collator.getInstance(Locale.ENGLISH);
            names.setStrength(Collator.PRIMARY);
            items.sort((a, b) -> names.compare(a.codeName, b.codeName));
        }
        return items;
    }
}
