class Order {
    private String productName;
    private int quantity;
    private double price;

    public Order(String productName, int quantity, double price) {
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }
}

class OrderCalculator {
    public double calculateTotalPrice(Order order) {
        double total = order.getQuantity() * order.getPrice() * 0.9;
        System.out.println("========================");
        System.out.println("товар: " + order.getProductName());
        System.out.println("кол-во: " + order.getQuantity());
        System.out.println("цена за шт: " + order.getPrice());
        System.out.println("итоговая сумма со скидкой: " + total);
        return total;
    }
}

class PaymentProcessor {
    public void processPayment(String paymentDetails) {
        System.out.println("========================");
        System.out.println("оплата прошла через: " + paymentDetails);
    }
}

class EmailService {
    public void sendConfirmationEmail(String email) {
        System.out.println("========================");
        System.out.println("письмо с подтверждением ушло на: " + email);
    }
}