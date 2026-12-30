public class Order {

    private OrderStatus status = OrderStatus.NEW;

    public Order() {
        this.status = OrderStatus.NEW;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void pay() {
        if (status == OrderStatus.NEW) {
            status = OrderStatus.PAID;
        } else {
            throw new InvalidOrderStateException("");
        }
    }

    public void cancel() throws PaidOrderCancelationException {
        if (status == OrderStatus.NEW) {
            status = OrderStatus.CANCELLED;
        }
        else if (status == OrderStatus.PAID) {
            throw new PaidOrderCancelationException("");
        } else {
            throw new InvalidOrderStateException("");
        }
    }
}
