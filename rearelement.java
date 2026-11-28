class Main {
    int q[] = {5, 10, 15, 20, 25};
    int front = 0, rear = 4;

    void rearElement() {
        if (front == -1 || front > rear)
            System.out.println("Queue is Empty");
        else
            System.out.println("Rear Element: " + q[rear]);
    }

    public static void main(String[] args) {
        Main obj = new Main();
        obj.rearElement();
    }
}
