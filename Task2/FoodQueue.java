public class FoodQueue {
    private class Node {
        FoodRequest data;
        Node next;

        Node(FoodRequest data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;   // frontu ve rearı tutacağız bu kuyrukta ve işlemlerimizi buna göre yaptık.
    private Node rear;
    private int count;

    public FoodQueue() { //Constructor
        this.front = null;
        this.rear = null;
        this.count = 0;
    }

    public void enqueue(FoodRequest request) { // kuyruğa eleman ekleme methodu.
        Node newNode = new Node(request);

        if (rear == null) {  // Boş kuyruga ilk elemanı ekleme
            front = newNode;
            rear = newNode;
        } else {  //eğer kuyruk boş değilde rearımızın arkasına yeni elemanı ekliyoruz
            rear.next = newNode;
            rear = newNode;
        }
        count++; // ekleme işlemi sonucunda size 1 artar.
    }

    public FoodRequest dequeue() {   // sipariş çıkarma.
        if (front == null) {   //boşsa çıkarılacak bir sipariş yoktur.
            System.out.println("Queue is empty.");
            return null;
        }

        FoodRequest removed = front.data; // kaldırılacak olan siparişin datasını bir yerde tutuyoruz.
        front = front.next;  // ve silme kaldırma işlemi yapılıyor.

        if (front == null) {   // silme işlemi sonucunda front null olduysa rearı  da null yapıyoruz yani artık kuyruk boş olmuş olur.
            rear = null;
        }

        count--; //silme işlemi sonucunda size azalır yani count.
        return removed;  // kaldırdıgımız siparişi geri döndürüyoruz
    }

    public int size() {
        return count;
    }

    public void printQueue() {
        if (front == null) {
            System.out.println("Queue is empty.");
            return;
        }

        Node temp = front;
        while (temp != null) {
            System.out.println(temp.data); // while ile her elemanın datasını tek tek yazdırıyoruz.
            temp = temp.next;
        }
    }
}
