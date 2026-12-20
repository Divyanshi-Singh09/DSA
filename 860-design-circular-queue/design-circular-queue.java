
class MyCircularQueue {

    int[] arr;
    int front;
    int rear;
    int size;
    int capacity;

    public MyCircularQueue(int k) {

        capacity = k;

        arr = new int[k];

        front = -1;
        rear = -1;

        size = 0;
    }

    // Insert element
    public boolean enQueue(int value) {

        if (isFull()) {
            return false;
        }

        if (isEmpty()) {
            front = 0;
        }

        rear = (rear + 1) % capacity;

        arr[rear] = value;

        size++;

        return true;
    }

    // Remove front element
    public boolean deQueue() {

        if (isEmpty()) {
            return false;
        }

        size--;

        if (size == 0) {

            front = -1;
            rear = -1;

        } else {

            front = (front + 1) % capacity;
        }

        return true;
    }

    // Get front element
    public int Front() {

        if (isEmpty()) {
            return -1;
        }

        return arr[front];
    }

    // Get rear element
    public int Rear() {

        if (isEmpty()) {
            return -1;
        }

        return arr[rear];
    }

    // Check empty
    public boolean isEmpty() {

        return size == 0;
    }

    // Check full
    public boolean isFull() {

        return size == capacity;
    }
}
