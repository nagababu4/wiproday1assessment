package com.demo.day8;

import java.util.*;
import java.io.File;

public class CartPersistence {

    public static void saveCart(ShoppingCart cart, String filePath) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(new File(filePath), cart.getItems());
    }
}