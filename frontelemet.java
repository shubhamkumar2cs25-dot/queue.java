class Main {
    int q[] = {15, 25, 35, 45, 55};
    int front = 0, rear = 4;

    void peek() {
        if (front == -1 || front > rear)
            System.out.println("Queue is Empty");
        else
            System.out.println("Front Element: " + q[front]);
    }

    public static void main(String[] args) {
        Main obj = new Main();
        obj.peek();
    }
}
