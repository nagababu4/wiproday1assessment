package com.demo.day8;

import java.util.HashMap;
import java.util.Map;

public class StockService {
    private static Map<String, Integer> stock = new HashMap<>();

    static {
        stock.put("P101", 10);
        stock.put("P102", 5);
    }

    public static boolean isStockAvailable(String productId, int requestedQty) {
        return stock.getOrDefault(productId, 0) >= requestedQty;
    }
}
