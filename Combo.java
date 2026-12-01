import java.util.ArrayList;
import java.util.List;

public class Combo implements CartItem {
    private String name;
    private List<CartItem> items = new ArrayList<>();

    public Combo(String name) {
        this.name = name;
    }

    public void add(CartItem item) {
        items.add(item);
    }

    public void remove(CartItem item) {
        items.remove(item);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "+ " + name + " (Combo): " + String.format("%,.0f", getPrice()) + "đ");
        for (CartItem item : items) {
            item.display(indent + "   ");
        }
    }
}
