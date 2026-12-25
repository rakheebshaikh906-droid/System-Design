interface Food {
    void prepare();
}

interface Drink {
    void serve();
}

// Food classes
class Biryani implements Food {
    public void prepare() {
        System.out.println("Preparing Biryani");
    }
}

class Pizza implements Food {
    public void prepare() {
        System.out.println("Preparing Pizza");
    }
}

// Drink classes
class Lassi implements Drink {
    public void serve() {
        System.out.println("Serving Lassi");
    }
}

class ColdDrink implements Drink {
    public void serve() {
        System.out.println("Serving Cold Drink");
    }
}

public class badExample {
    public static void main(String[] args) {

        String type = "Indian";

        Food food;
        Drink drink;

        if (type.equalsIgnoreCase("Indian")) {

            food = new Biryani();
            drink = new Lassi();

        } else if (type.equalsIgnoreCase("Italian")) {

            food = new Pizza();
            drink = new ColdDrink();

        } else {
            throw new IllegalArgumentException("Invalid type");
        }

        food.prepare();
        drink.serve();
    }
}