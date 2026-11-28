import java.util.*;

class Main {
    int q[] = new int[5];
    int front = -1, rear = -1;

    void enqueue(int x) {
        if (rear == 4) {
            System.out.println("Queue Overflow");
        } else {
            if (front == -1)
                front = 0;
            q[++rear] = x;
        }
    }

    void display() {
        if (front == -1) {
            System.out.println("Queue is Empty");
            return;
        }
        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++)
            System.out.print(q[i] + " ");
    }

    public static void main(String[] args) {
        Main obj = new Main();
        obj.enqueue(10);
        obj.enqueue(20);
        obj.enqueue(30);
        obj.enqueue(40);
        obj.enqueue(50);
        obj.display();
    }
}
