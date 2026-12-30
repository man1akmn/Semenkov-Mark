public class Main {
    public static void main(String[] args) {
        Order order = new Order();

        try {
            order.pay();
        } catch (Exception e) {
            System.out.println(e.getClass());
        }

        System.out.println(order.getStatus());

        try {
            order.cancel();
        } catch (PaidOrderCancelationException | InvalidOrderStateException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println(order.getStatus());
        }

        try {
            order.pay();
        } catch (Exception e) {
            System.out.println(e.getClass());
        }

        System.out.println(order.getStatus());
    }
}