package learn.springboot;

public class OrderService
{
    private Payment payment;

    public OrderService(Payment paymentService) {
        this.payment = paymentService;
        System.out.println("OrderService constructor called");
    }

//    public void setPaymentServiceBean(Payment paymentService) {
//        this.payment = paymentService;
//        System.out.println("setter method of orderservice is called");
//    }
    public void placeOrder() {
        payment.pay();
        System.out.println("Order placed: ");
    }
}
