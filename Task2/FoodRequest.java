public class FoodRequest {     // Burada garsonnun bakacağı listeye değil mutfağın ilgileneceği yemek kuyrugunu tasarlayacağız
    private int orderId;
    private int foodRequestCount;
    private long requestTime;

    public FoodRequest(int orderId, int foodRequestCount, long requestTime) {
        this.orderId = orderId;
        this.foodRequestCount = foodRequestCount;
        this.requestTime = requestTime;
    }

    public int getOrderId() { //memberlarımıza getterlar ile ulaşmak zorundayız çünkü private lar.
        return orderId;
    }
    public int getFoodRequestCount() {
        return foodRequestCount;
    }

    public long getRequestTime() {
        return requestTime;
    }

    public String toString() {
        return "Order ID: " + orderId
                + " | Request Count: " + foodRequestCount
                + " | Request Time: " + requestTime;
    }
}
