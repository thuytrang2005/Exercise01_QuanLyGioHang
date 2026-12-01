import java.util.List;

public class ShoppingCartIterator implements CartIterator {
    private List<CartItem> items;
    private int index = 0;

    public ShoppingCartIterator(ShoppingCart cart) {
        this.items = cart.getItems();
    }

    @Override
    public boolean hasNext() {
        return index < items.size();
    }

    @Override
    public CartItem next() {
        if (hasNext()) {
            return items.get(index++);
        }
        return null;
    }
}
