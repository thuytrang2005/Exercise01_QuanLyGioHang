public class InsuranceDecorator extends OrderDecorator {
    public InsuranceDecorator(Order decoratedOrder) {
        super(decoratedOrder);
    }

    @Override
    public double getCost() {
        return super.getCost() + 50000;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Bảo hiểm rơi vỡ (50.000đ)";
    }
}
