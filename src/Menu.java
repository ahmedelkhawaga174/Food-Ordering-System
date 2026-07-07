import java.util.ArrayList;

public class Menu {
    ArrayList<MenuItem> items = new ArrayList<>();
    public Menu() {
        items.add(new MenuItem(1, "Grilled Chicken", 200));
        items.add(new MenuItem(2, "Fried Chicken", 250));
        items.add(new MenuItem(3, "Pizza", 300));
        items.add(new MenuItem(4, "Fries", 50));
        items.add(new MenuItem(5, "Water", 10));
        items.add(new MenuItem(6, "Cola", 20));
    }
    public  void showMenu()
    {

        System.out.println("===== MENU =====");

        for (MenuItem item : items) {
            System.out.println(item.getId() + ". "
                    + item.getName()
                    + " - "
                    + item.getPrice() + " EGP");
        }
    }
    public MenuItem getItemById(int id) {

        for (MenuItem item : items) {
            if (item.getId() == id) {
                return item;
            }
        }

        return null;
    }
    }

