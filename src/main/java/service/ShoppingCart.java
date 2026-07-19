package service; // здесь я пользовалась помощью ИИ

import model.Food;

public class ShoppingCart {
    private Food[] items;

    public ShoppingCart(Food[] items) {
        this.items = items;
    }

    public double getTotalPriceWithoutDiscount() {
        double total = 0;
        for(int i = 0; i < items.length; i++) {
            total = total + items[i].getAmount() * items[i].getPrice();
        }
        return total;
    }
    public double getTotalPriceWithDiscount() {
        double total = 0;
        for (int i = 0; i < items.length; i++) {
            double price = items[i].getAmount() * items[i].getPrice();
            double discount = items[i].getDiscount();
            total = total + (price - price * discount / 100);
        }
        return total;
    }
    public double getVegetarianPrice(){
        double total = 0;
        for (int i = 0; i < items.length; i++) {
            if (items[i].isVegetarian()) {
                total = total + items[i].getAmount() * items[i].getPrice();
            }
        }
            return total;
    }
}
