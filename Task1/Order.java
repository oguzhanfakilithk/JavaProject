public class Order {
    private int orderId;
    private String customerName;
    private int tableNumber;
    private int itemCount;
    private long Ordertime;

    public Order(int orderId, String customerName, int tableNumber, int itemCount, long orderTime) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.tableNumber = tableNumber;
        this.itemCount = itemCount;
        this.Ordertime = orderTime;
    }

    public int getOrderId() { // private oldukları için tek tek getter yazıyoruz.
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public int getItemCount() {
        return itemCount;
    }

    public long getOrderTime() {
        return Ordertime;
    }
    public String toString() {  //Bu methodumuzda da düzenli bir tablo oluşturabilmek için toString methodumuzu kullandık.
        return "ID: " + orderId
                + " | Customer: " + customerName
                + " | Table: " + tableNumber
                + " | Items: " + itemCount
                    + " | Time: " + Ordertime ;
    }
}