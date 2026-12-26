public class Demo {
    public static void main(String[] args) {
        OrderList list = new OrderList();

        list.addOrder(new Order(1, "Tuna", 3, 2, 1410));
        list.addOrder(new Order(2, "Oğuzhan", 5, 4, 1415));
        list.addOrder(new Order(3, "Kerem", 1, 1, 1420));
        list.addOrder(new Order(4, "Batuhan", 2, 3, 1425));
        list.addOrder(new Order(5, "Nihat", 4, 2, 1430));


        // ilk 5 siparişi yazdırdıktan sonra search remove ve ekleme işlemlerimizi mainde kontrol ettim.
        System.out.println("--First 5 Orders--");
        list.printList();

        System.out.println("\n-- Removing Order ID 3 --");
        list.removeOrder(3);

        System.out.println("\n-- Searching Order ID 4 --");
        Order found = list.findOrder(4);
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Order not found!!");
        }

        System.out.println("\n-- Final Order List ---");
        list.printList();


        // Task 2 başlangıcı.
        System.out.println("\n== TASK 2 ==");
        FoodQueue queue = new FoodQueue(); // yemek sırasından bir kuyruk nesnesi oluşturuyoruz

        FoodRequest r1 = new FoodRequest(1, 2, 1410);
        FoodRequest r2 = new FoodRequest(2, 4, 1412);
        FoodRequest r3 = new FoodRequest(3, 1, 1415);
        FoodRequest r4 = new FoodRequest(4, 3, 1418);
        FoodRequest r5 = new FoodRequest(5, 2, 1420);
        FoodRequest r6 = new FoodRequest(6, 5, 1422);
        FoodRequest r7 = new FoodRequest(7, 1, 1425);
        FoodRequest r8 = new FoodRequest(8, 3, 1428);

        //siparişleri mutfak sırasına eklemeye başlayalım
        queue.enqueue(r1);
        queue.enqueue(r2);
        queue.enqueue(r3);
        queue.enqueue(r4);
        queue.enqueue(r5);
        queue.enqueue(r6);
        queue.enqueue(r7);
        queue.enqueue(r8);

        queue.printQueue();

        System.out.println("-- 3 Siparis Hazırlanıyor ---");
        System.out.println("Islenen: " + queue.dequeue());
        System.out.println("Islenen: " + queue.dequeue());
        System.out.println("Islenen: " + queue.dequeue());

        System.out.println("--- Kalan Sipariş Sayısı (Sayi: " + queue.size() + ") ---");
        queue.printQueue();
    }
    }
