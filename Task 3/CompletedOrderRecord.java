public class CompletedOrderRecord {
    //fişin içeriğini belirledim id si müşteri ismi ve tamamlanma zamanı yazacak.
    private int orderId;
    private String customerName;
    private long completionTime;

    public CompletedOrderRecord(int orderId, String customerName, long completionTime) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.completionTime = completionTime;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public long getCompletionTime() {
        return completionTime;
    }
    public String toString() {
        return "Order ID: " + orderId
                + " | Customer: " + customerName
                + " | Completion Time: " + completionTime;
    }
}
