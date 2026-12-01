public class ExpressDeliveryDecorator extends OrderDecorator {
    public ExpressDeliveryDecorator(Order decoratedOrder) {
        super(decoratedOrder);
    }

    @Override
    public double getCost() {
        return super.getCost() + 30000;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Giao hỏa tốc (30.000đ)";
    }
}
