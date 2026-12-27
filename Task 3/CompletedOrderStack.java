public class CompletedOrderStack {
    private class Node {  // bu classın kendisine özel bir Node classı yazdım.
        CompletedOrderRecord data;
        Node next;

        Node(CompletedOrderRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;

    public CompletedOrderStack() {
        this.top = null;
    }

    public void push(CompletedOrderRecord record) {   // yeni bir fiş ekleme methodu.Stackte üste ekleriz.
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
    }

    public CompletedOrderRecord pop() {  // çıkarma methodu. boşsa bişey yapma boş değilse kaldırılan nodun datasını döndür.
        if (top == null) {
            System.out.println("Stack is empty.");
            return null;
        }

        CompletedOrderRecord removed = top.data;
        top = top.next;
        return removed;
    }

    public CompletedOrderRecord peek() {  // en baştaki elemanı geri döndürürr.
        if (top == null) {
            System.out.println("Stack is empty.");
            return null;
        }

        return top.data;
    }

    public void printStack() {   // oluşturdugumuz stacki baştan sona yazdırırırz.
        if (top == null) {
            System.out.println("Stack is empty.");
            return;
        }

        Node temp = top;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}
