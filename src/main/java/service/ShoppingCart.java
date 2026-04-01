package service;

import model.Food;
import model.Discountable;

public class ShoppingCart {
    private Food[] items;

    public ShoppingCart(Food[] items) {
        this.items = items;
    }

    public double getTotalPriceWithoutDiscount() {
        double total = 0;
        for (int i = 0; i < items.length; i++) {
            Food item = items[i];
            double price = item.getAmount() * item.getPrice();
            total += price;
        }
        return total;
    }

    public double getTotalPriceWithDiscount() {
        double total = 0;
        for (int i = 0; i < items.length; i++) {
            Food item = items[i];
            double itemTotal = item.getAmount() * item.getPrice();
            if (item instanceof Discountable) {
                double discount = ((Discountable) item).getDiscount();
                double discountedPrice = itemTotal * (1 - discount / 100);
                total += discountedPrice;
            } else {
                total += itemTotal;
            }
        }
        return total;
    }

    public double getVegetarianProductsTotalPrice() {
        double total = 0;
        for (int i = 0; i < items.length; i++) {
            Food item = items[i];
            if (item.isVegetarian()) {
                double price = item.getAmount() * item.getPrice();
                total += price;
            }
        }
        return total;
    }
}