import model.Apple;
import model.Food;
import model.Meat;
import service.ShoppingCart;

public class main {
    public static void main(String[] args){
        Meat meat = new Meat(5,100);
        Apple redApple = new Apple(10,50, "red");
        Apple greenApple = new Apple(8,60,"green");

        Food[] products= {meat,redApple,greenApple};

        ShoppingCart cart = new ShoppingCart(products);

        System.out.println("Сумма без скидки: " + cart.getTotalPriceWithoutDiscount());

        System.out.println("Сумма со скидкой: " + cart.getTotalPriceWithDiscount());

        System.out.println("Вегетарианские продукты без скидки: " + cart.getVegetarianPrice());
    }
}
