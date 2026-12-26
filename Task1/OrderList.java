public class OrderList {

    private class Node {
        Order data;
        Node next;

        Node(Order data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

    //Default Constructorımız.
    public OrderList() {
        this.head = null;
    }
    //Listeye Sipariş ekleme methodu..
    public void addOrder(Order o) {    // Order türünde o parametresi veriyoruz
        Node newNode = new Node(o);   //oluşturulan Node türünde nodumuza bu parametre olarak girilen O harfini atıyoruz.

        if (head == null) { //Boş bir listeyse eklenen eleman baş oluyor head yani.
            head = newNode;
            return;
        }

        Node temp = head; // burda da sona eleman ekleme yapmaya çalışıyoruz tail olmadıgı için while kullandık.
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode; // temp son elemanı gösteriyodu ve onun bir sağ tarafına yeni orderımızı ekledik yani sona.
    }

    public void removeOrder(int id) { //Sipariş silme kaldırma methodumuzç.
        if (head == null) { //Liste boşsa bir sipariş kaldıramazsın.
            System.out.println("List is empty.");
            return;
        }

        if (head.data.getOrderId() == id) { // burda da kaldırmak istedimiz orderın id sini sahibini arıyoruz.
            head = head.next;
            System.out.println("Order " + id + " removed.");
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            if (temp.next.data.getOrderId() == id) {
                temp.next = temp.next.next;
                System.out.println("Order " + id + " removed.");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Order " + id + " not found.");
    }

    public Order findOrder(int id) {    // o id ye sahip kişinin siparişini bize geri döndürür return ile.
        Node temp = head;
        while (temp != null) {
            if (temp.data.getOrderId() == id) {
                return temp.data;
            }
            temp = temp.next;
        }
        return null;
    }

    public void printList() {  // en son sipariş listemizin tamamını burda yazdırıyoruz while döngüsü kullanarak.
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node temp = head;   //geçici temporary temp kullanıp head den başlattıktan sonra tek tek liste elemanlarını gezdik.
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}