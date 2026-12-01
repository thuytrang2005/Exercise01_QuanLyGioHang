public class BaseOrder implements Order {
    private ShoppingCart cart;

    public BaseOrder(ShoppingCart cart) {
        this.cart = cart;
    }

    @Override
    public double getCost() {
        return cart.getTotalPrice();
    }

    @Override
    public String getDescription() {
        return "Đơn hàng gốc";
    }
}
