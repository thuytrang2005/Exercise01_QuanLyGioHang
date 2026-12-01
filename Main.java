public class Main {
    public static void main(String[] args) {
        // 1. Tao san pham (Composite Pattern)
        CartItem book = new Product("Sach Design Patterns", 300000);
        CartItem pen = new Product("But ky", 50000);

        // 2. Tao Combo
        Combo studentCombo = new Combo("Combo Sinh Vien");
        studentCombo.add(new Product("Tai nghe", 400000));
        studentCombo.add(new Product("Chuot", 200000));

        // 3. Them vao gio hang va duyet bang Iterator (Iterator Pattern)
        ShoppingCart cart = new ShoppingCart();
        cart.addItem(book);
        cart.addItem(pen);
        cart.addItem(studentCombo);

        System.out.println("DANH SACH SAN PHAM TRONG GIO HANG");
        CartIterator iterator = cart.createIterator();
        while (iterator.hasNext()) {
            CartItem item = iterator.next();
            item.display("");
        }

        double originalTotal = cart.getTotalPrice();
        System.out.printf("Tong tien goc: %,.0fd\n\n", originalTotal);

        // 4. Ap dung dich vu bo sung bang Decorator (Decorator Pattern)
        Order order = new BaseOrder(cart);
        order = new GiftWrapDecorator(order);
        order = new ExpressDeliveryDecorator(order);

        System.out.println("DICH VU BO SUNG");
        System.out.println("Mo ta don hang: " + order.getDescription());
        System.out.printf("Tong tien sau dich vu: %,.0fd\n\n", order.getCost());

        // 5. Ap dung chinh sach giam gia bang Strategy (Strategy Pattern)
        System.out.println("THANH TOAN VA GIAM GIA");
        Payment payment = new Payment(new PercentageDiscount(10));
        double finalAmount1 = payment.calculateFinalAmount(order.getCost());
        System.out.printf("Ap dung giam gia 10%%: %,.0fd\n", finalAmount1);

        payment.setDiscountStrategy(new FixedDiscount(150000));
        double finalAmount2 = payment.calculateFinalAmount(order.getCost());
        System.out.printf("Doi sang giam truc tiep 150.000d: %,.0fd\n", finalAmount2);
    }
}