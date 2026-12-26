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
    }
    }
