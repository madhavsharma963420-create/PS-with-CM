class circu {

    public static void main(String args[]) {
        circu q = new circu();
        q.enqueue(10);
        q.enqueue(20);
        q.display();
    }

    void enqueue(int value) {
        System.out.println("Inserted " + value);
    }

    void display() {
        System.out.println("Display Queue");
    }
}