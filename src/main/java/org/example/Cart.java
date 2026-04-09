package org.example;

import java.util.ArrayList;

public class Cart implements Buyable {
    ArrayList<Product> products = new ArrayList<>();

    @Override
    public void addToCart(Product product) {
        products.add(product);
        System.out.println("Mashu product qo'shildi");
    }

    public void removeFromCart(int index) {
        if (index >= 0 && index < products.size()) {
            products.remove(index);
        }
    }

    public void showCart() {
        for (Product product : products) {
            System.out.println(product);
        }
    }

    public double getTotalPrice() {
        double total = 0;
        for (Product product : products) {
            total += product.getPrice();
        }
        return total;

    }
}
