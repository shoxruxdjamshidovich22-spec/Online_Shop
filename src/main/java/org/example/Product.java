package org.example;

public class Product {
    private String Name;
    private double Price;
    private Category Category;

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public double getPrice() {
        return Price;
    }

    public void setPrice(double price) {
        Price = price;
    }

    public Category getCategory() {
        return Category;
    }

    public void setCategory(Category category) {
        Category = category;
    }

    @Override
    public String toString() {
        return "Product{" +
                "Name='" + Name + '\'' +
                ", Price=" + Price +
                ", Category=" + Category +
                '}';
    }

    public Product(String name, double price, Category category) {
        Name = name;
        Price = price;
        Category = category;
    }
}
