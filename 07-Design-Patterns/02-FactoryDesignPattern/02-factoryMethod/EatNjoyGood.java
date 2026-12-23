interface Food {
    void prepare();
}

// Concrete Products
class Pizza implements Food {
    public void prepare() {
        System.out.println("Preparing Pizza...");
    }
}

class Burger implements Food {
    public void prepare() {
        System.out.println("Preparing Burger...");
    }
}

class Sandwich implements Food {
    public void prepare() {
        System.out.println("Preparing Sandwich...");
    }
}

// Parent Factory
abstract class FoodFactory {
    abstract Food createFood();

    void orderFood() {
        Food food = createFood();
        food.prepare();
    }
}

// Child Factories
class PizzaFactory extends FoodFactory {
    Food createFood() {
        return new Pizza();
    }
}

class BurgerFactory extends FoodFactory {
    Food createFood() {
        return new Burger();
    }
}

class SandwichFactory extends FoodFactory {
    Food createFood() {
        return new Sandwich();
    }
}

// Main Class
public class EatNjoyGood {
    public static void main(String[] args) {

        FoodFactory factory;

        factory = new PizzaFactory();
        factory.orderFood();

        factory = new BurgerFactory();
        factory.orderFood();

        factory = new SandwichFactory();
        factory.orderFood();
    }
}