class Node {
    int data;
    Node next;
    Node(int data) { this.data = data; }
}

class Queue {
    private Node front, rear;

    void enqueue(int data) {
        Node newNode = new Node(data);
        if (rear == null) front = rear = newNode;
        else {
            rear.next = newNode;
            rear = newNode;
        }
        System.out.println(data + " enqueued");
    }

    int dequeue() {
        if (front == null) return -1; // Empty queue
        int value = front.data;
        front = front.next;
        if (front == null) rear = null; // Queue becomes empty
        return value;
    }

    void display() {
        if (front == null) { System.out.println("Queue is empty!"); return; }
        Node temp = front;
        while (temp != null) { System.out.print(temp.data + " "); temp = temp.next; }
        System.out.println();
    }
}

public class QueueLinkedList {
    public static void main(String[] args) {
        Queue queue = new Queue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.display();
        queue.dequeue();
        queue.display();
    }
}