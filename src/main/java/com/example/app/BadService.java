
package com.example.app;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class BadService {

    // Memory leak: infinite growing list
    private static List<String> cache = new ArrayList<>();

    public void addItem(String x) {
        cache.add(x);
    }

    public void doRaceCondition() {
        // No sync
        for (int i = 0; i < 100000; i++) {
            cache.add("X");
        }
    }
}
