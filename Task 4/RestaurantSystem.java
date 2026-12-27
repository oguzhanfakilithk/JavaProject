public class RestaurantSystem {
    private OrderList orderList;
    private FoodQueue foodQueue;
    private CompletedOrderStack completedOrders;

    public RestaurantSystem() {
        orderList = new OrderList();
        foodQueue = new FoodQueue();
        completedOrders = new CompletedOrderStack();
    }
    public void addOrder(Order order) {
        orderList.addOrder(order);
    }
    public void addFoodRequest(FoodRequest request) {
        foodQueue.enqueue(request);
    }

    public void addCompletedOrder(CompletedOrderRecord record) {
        completedOrders.push(record);
    }

    public void processFoodRequest() {
        FoodRequest req = foodQueue.dequeue();
        if (req == null) {
            return;
        }

        Order order = orderList.findOrder(req.getOrderId());
        if (order != null) {
            orderList.removeOrder(order.getOrderId());

            CompletedOrderRecord record = new CompletedOrderRecord(
                    order.getOrderId(),
                    order.getCustomerName(),
                    req.getRequestTime()
            );
            completedOrders.push(record);

            System.out.println("Processed -> Order ID: " + order.getOrderId());
        }
    }

    public void printSystemState() {
        System.out.println("\n--- Active Orders (Linked List) ---");
        orderList.printList();


        System.out.println("\n--- Pending Food Requests (Queue) ---");
        foodQueue.printQueue();

        System.out.println("\n--- Completed Orders (Stack) ---");
        completedOrders.printStack();
    }



    static void bubbleSort(Order[] arr) {   //bubblesort sıralaması lecture pdflerinde mevcut.
        int n = arr.length;
        Order temp = null;
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < (n - i); j++) {
                if (arr[j - 1].getOrderTime() > arr[j].getOrderTime()) {
                    // swap elements
                    temp = arr[j - 1];
                    arr[j - 1] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }

    public void sortOrdersByWaitingTime() {
        Order[] arr = orderList.toArray();
        bubbleSort(arr);

        System.out.println("\nSorted Orders (Longest Waiting First) ");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}