
package com.example.himalayanpinksalt;

import java.util.ArrayList;

public class ProductData {

    private static final ArrayList<Product> products = new ArrayList<>();

    static {
        products.add(new Product(
                1,
                "Himalayan Pink Salt",
                "Natural edible pink salt",
                500,
                100
        ));

        products.add(new Product(
                2,
                "Pink Salt Lamp",
                "Natural Himalayan salt lamp",
                1500,
                25
        ));

        products.add(new Product(
                3,
                "Pink Salt Cooking Slab",
                "Natural cooking and serving slab",
                2500,
                15
        ));

        products.add(new Product(
                4,
                "Pink Salt Bath Salt",
                "Himalayan pink bath salt",
                800,
                50
        ));

        products.add(new Product(
                5,
                "Pink Salt Grinder",
                "Pink salt grinder bottle",
                650,
                40
        ));
    }

    public static ArrayList<Product> getProducts() {
        return products;
    }

    public static void addProduct(Product product) {
        products.add(product);
    }

    public static void deleteProduct(int id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == id) {
                products.remove(i);
                break;
            }
        }
    }

    public static void updateProduct(Product updatedProduct) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == updatedProduct.getId()) {
                products.set(i, updatedProduct);
                break;
            }
        }
    }
}
