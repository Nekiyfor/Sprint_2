package model;

import model.constants.Colour;
import static model.constants.Discount.DISCOUNT;

public class Apple extends Food implements Discountable {
    private String colour;

    public Apple(int amount, double price, String colour) {
        super(amount, price);
        this.colour = colour;
        this.isVegetarian = true;
    }

    @Override
    public double getDiscount() {
        if (colour.equals(Colour.RED)) {
            return DISCOUNT;
        }
        return 0;
    }
}

