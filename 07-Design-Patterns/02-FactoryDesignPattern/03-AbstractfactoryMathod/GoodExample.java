interface Mainfood {
    void prepare();
}

interface drink {
    void serve();
}

// indian food
class biryani implements Mainfood {
    public void prepare() {
        System.out.println("prepare biryani");
    }
}

class lassi implements drink {
    public void serve() {
        System.out.println("seerve the lassi");
    }
}

// italian food
class pizza implements Mainfood {
    public void prepare() {
        System.out.println("prepare pizza");
    }
}

class coldDrink implements drink {
    public void serve() {
        System.out.println(" serve the cold drink");
    }
}

// main factory
interface Mainfactory {
    Mainfood createMainfood();

    drink givedrink();
}

// concate factory
class indian implements Mainfactory {
    public Mainfood createMainfood() {
        return new biryani();
    }

    public drink givedrink() {
        return new lassi();
    }
}

class italian implements Mainfactory {
    public Mainfood createMainfood() {
        return new pizza();
    }

    public drink givedrink() {
        return new coldDrink();
    }
}

public class GoodExample {
    public static void main(String[] args) {
        Mainfactory factory = new indian();

        Mainfood food = factory.createMainfood();
        drink drinkk = factory.givedrink();

        food.prepare();
        drinkk.serve();
    }
}
