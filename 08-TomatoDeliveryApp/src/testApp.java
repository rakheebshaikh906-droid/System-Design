
import models.MenuItem;
import models.Restaurant;
import models.User;

public class testApp {
    public static void main(String[] args) {
        MenuItem item1 = new MenuItem(1, "Margherita Pizza", 250.0, "Pizza");
        MenuItem item2 = new MenuItem(2, "Veggie Burger", 150.0, "Burger");
        User user = new User(1, "John Doe", "john.doe@example.com", "password123");
        Restaurant restaurant = new Restaurant(1, "Pizza Palace", "123 Main St");
        restaurant.addMenuItem(item1);
        restaurant.addMenuItem(item2);
        restaurant.showMenu();
        user.displayUserInfo();

    }
}
