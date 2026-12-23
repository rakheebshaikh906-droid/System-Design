interface Food {
    void prepare();
}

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

public class EatNjoyBad {
    public static void main(String[] args) {

        Food food;

        String type = "pizza";

        if (type.equalsIgnoreCase("pizza")) {
            food = new Pizza();
        } else if (type.equalsIgnoreCase("burger")) {
            food = new Burger();
        } else if (type.equalsIgnoreCase("sandwich")) {
            food = new Sandwich();
        } else {
            throw new IllegalArgumentException("Invalid food type");
        }

        food.prepare();
    }
}