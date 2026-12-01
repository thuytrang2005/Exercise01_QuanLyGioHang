import java.util.ArrayList;
import java.util.List;

public class ShoppingCart implements CartIterable {
    private List<CartItem> items = new ArrayList<>();

    public void addItem(CartItem item) {
        items.add(item);
    }

    public void removeItem(CartItem item) {
        items.remove(item);
    }

    public double getTotalPrice() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    @Override
    public CartIterator createIterator() {
        return new ShoppingCartIterator(this);
    }

    public List<CartItem> getItems() {
        return items;
    }
}
