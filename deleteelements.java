class Main {
    int q[] = {10, 20, 30, 40, 50};
    int front = 0, rear = 4;

    void dequeue() {
        if (front == -1 || front > rear) {
            System.out.println("Queue Underflow");
        } else {
            System.out.println("Deleted Element: " + q[front]);
            front++;
        }
    }

    void display() {
        if (front > rear) {
            System.out.println("Queue is Empty");
            return;
        }
        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++)
            System.out.print(q[i] + " ");
    }

    public static void main(String[] args) {
        Main obj = new Main();
        obj.dequeue();
        obj.display();
    }
}
