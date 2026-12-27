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




        // Task3 Başlangıç.
        System.out.println("\n=== TASK 3: COMPLETED ORDER STACK ===");
        CompletedOrderStack stack = new CompletedOrderStack();

        CompletedOrderRecord c1 = new CompletedOrderRecord(1, "Ahmet", 1430);
        CompletedOrderRecord c2 = new CompletedOrderRecord(2, "Elif", 1435);
        CompletedOrderRecord c3 = new CompletedOrderRecord(3, "Mehmet", 1440);
        CompletedOrderRecord c4 = new CompletedOrderRecord(4, "Zeynep", 1445);
        CompletedOrderRecord c5 = new CompletedOrderRecord(5, "Can", 1450);

        // Fiş ekleme aşaması. c1,c2,c3,c4,c5
        stack.push(c1);
        stack.push(c2);
        stack.push(c3);
        stack.push(c4);
        stack.push(c5);

        System.out.println("- Initial 5 Completed Orders -");
        stack.printStack();

        System.out.println("\n- Top Record (Peek) -");
        System.out.println("Most Recent: " + stack.peek());

        System.out.println("\n- Popping 2 Records -");
        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());

        System.out.println("\n- Remaining Stack -");
        stack.printStack();


        // __Task4 Başlangıç__
                System.out.println("\n== TASK 4: RESTAURANT SYSTEM ==");
        RestaurantSystem system = new RestaurantSystem();

        // 10 siparis
        Order o1 = new Order(1, "Ahmet", 1, 2, 1435);
        Order o2 = new Order(2, "Elif", 2, 3, 1410);
        Order o3 = new Order(3, "Mehmet", 3, 1, 1445);
        Order o4 = new Order(4, "Zeynep", 4, 4, 1405);
        Order o5 = new Order(5, "Can", 5, 2, 1425);
        Order o6 = new Order(6, "Selin", 6, 3, 1415);
        Order o7 = new Order(7, "Burak", 7, 1, 1450);
        Order o8 = new Order(8, "Deniz", 8, 2, 1420);
        Order o9 = new Order(9, "Ece", 9, 5, 1440);
        Order o10 = new Order(10, "Emre", 10, 2, 1430);

        system.addOrder(o1);
        system.addOrder(o2);
        system.addOrder(o3);
        system.addOrder(o4);
        system.addOrder(o5);
        system.addOrder(o6);
        system.addOrder(o7);
        system.addOrder(o8);
        system.addOrder(o9);
        system.addOrder(o10);

        // 5 adet yemek isteği
        FoodRequest fr1 = new FoodRequest(1, 2, 1436);
        FoodRequest fr2 = new FoodRequest(2, 3, 1411);
        FoodRequest fr3 = new FoodRequest(3, 1, 1446);
        FoodRequest fr4 = new FoodRequest(4, 4, 1406);
        FoodRequest fr5 = new FoodRequest(5, 2, 1426);

        system.addFoodRequest(fr1);
        system.addFoodRequest(fr2);
        system.addFoodRequest(fr3);
        system.addFoodRequest(fr4);
        system.addFoodRequest(fr5);

        // 2 tane tamamlanan yemeğin fişi
        CompletedOrderRecord rec1 = new CompletedOrderRecord(101, "Ayse", 1400);
        CompletedOrderRecord rec2 = new CompletedOrderRecord(102, "Kerem", 1402);

        system.addCompletedOrder(rec1);
        system.addCompletedOrder(rec2);

        // 4 talebi isle
        System.out.println("\n--- Processing 4 Requests ---");
        system.processFoodRequest();
        system.processFoodRequest();
        system.processFoodRequest();
        system.processFoodRequest();

        // Son durumu yazdir ve sirala
        system.printSystemState();
        system.sortOrdersByWaitingTime();
    }
    }
