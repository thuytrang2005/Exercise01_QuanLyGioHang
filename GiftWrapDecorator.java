public class GiftWrapDecorator extends OrderDecorator {
    public GiftWrapDecorator(Order decoratedOrder) {
        super(decoratedOrder);
    }

    @Override
    public double getCost() {
        return super.getCost() + 20000;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Gói quà (20.000đ)";
    }
}
