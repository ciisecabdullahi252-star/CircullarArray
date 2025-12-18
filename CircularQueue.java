import java.util.NoSuchElementException;
import java.util.Scanner;

public class CircularQueue<E> {

    private static final int DEFAULT_CAPACITY = 5;

    private int head;
    private int tail;
    private int elementsCount;
    private E[] buffer;

    // Constructors
    public CircularQueue(int capacity) {
        this.head = 0;
        this.tail = 0;
        this.elementsCount = 0;
        this.buffer = (E[]) new Object[capacity];
    }

    public CircularQueue() {
        this(DEFAULT_CAPACITY);
    }

    // Basic checks
    public int length() {
        return elementsCount;
    }

    public boolean empty() {
        return elementsCount == 0;
    }

    public boolean full() {
        return elementsCount == buffer.length;
    }

    // Add element (enqueue)
    public void add(E item) {
        if (full()) {
            throw new NoSuchElementException("Queue is full");
        }

        if (contains(item)) {
            System.out.println("Duplicate element not allowed");
            return;
        }

        buffer[tail] = item;
        tail = (tail + 1) % buffer.length;
        elementsCount++;
    }

    // Remove front element (dequeue)
    public E remove() {
        if (empty()) {
            throw new NoSuchElementException("Queue is empty");
        }

        E removedItem = buffer[head];
        buffer[head] = null;
        head = (head + 1) % buffer.length;
        elementsCount--;

        return removedItem;
    }

    // Peek first element
    public E peek() {
        if (empty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return buffer[head];
    }

    // Search element
    public void search(E target) {
        int cursor = head;

        for (int i = 0; i < elementsCount; i++) {
            if (buffer[cursor] == target) {
                System.out.println("Element found at index: " + cursor);
                return;
            }
            cursor = (cursor + 1) % buffer.length;
        }

        System.out.println("Element not found");
    }

    // Print all elements
    public void display() {
        if (empty()) {
            throw new NoSuchElementException("Queue is empty");
        }

        int cursor = head;
        for (int i = 0; i < elementsCount; i++) {
            System.out.print(buffer[cursor] + " ");
            cursor = (cursor + 1) % buffer.length;
        }
        System.out.println();
    }

    // Check duplicate
    private boolean contains(E item) {
        int cursor = head;

        for (int i = 0; i < elementsCount; i++) {
            if (buffer[cursor] == item) {
                return true;
            }
            cursor = (cursor + 1) % buffer.length;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        int capacity = inp.nextInt();
        CircularQueue<Integer> integer = new CircularQueue<>(capacity);
        integer.add(56);
        integer.add(77);
        integer.add(88);
        integer.display();
        integer.remove();
    }
}