package oy.interact.tira.student;

import oy.interact.tira.util.QueueInterface;

public class ArrayQueue<E> implements QueueInterface<E> {
    private E[] array;
    private int head;
    private int tail;

    private static final int DEFAULT_QUEUE_SIZE = 32;

    @SuppressWarnings("unchecked")
    public ArrayQueue() {
        this.array = (E[])new Object[DEFAULT_QUEUE_SIZE];
        this.head = 0;
        this.tail = 0;
    }

    @SuppressWarnings("unchecked")
    public ArrayQueue(int size) {
        this.array = (E[])new Object[size];
        this.head = 0;
        this.tail = 0;
    }

    @Override
    public int capacity() {
        return this.array.length;
    }

    @Override
    public void enqueue(E element) throws OutOfMemoryError, NullPointerException {
        if (element == null) {
            throw new NullPointerException("Element is null");
        }
        if (size() == capacity()) {
            reallocate();
        }
        this.array[tail++] = element;
        if (tail == capacity()) {
            tail = 0;
        }
    }

    @Override
    public E dequeue() throws IllegalStateException {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty"); 
        }
        E removedElement = this.array[head];
        this.array[head++] = null;
        if (head == capacity()) {
            head = 0;
        }
        return removedElement;
    }

    @Override
    public E element() throws IllegalStateException {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return this.array[head];
    }

    @Override
    public int size() {
        if (head == tail) {
            return array[head] == null ? 0 : capacity();
        }
        if (tail > head) {
            return tail - head;
        }
        return capacity() - (head - tail);
    }

    @Override
    public boolean isEmpty() {
        return size() == 0;
    }

    @SuppressWarnings("unchecked")
    @Override
    public void clear() {
        this.array = (E[])new Object[DEFAULT_QUEUE_SIZE];
        head = 0;
        tail = 0;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        result.append('[');
        int index = head;
        for (int count = 0; count < size(); count++) {
            result.append(this.array[index++]);
            if (index == capacity()) {
                index = 0;
            }
            if (index != tail) {
                result.append(", ");
            }
        }
        result.append(']');

        return result.toString();
    }

    private void reallocate() throws OutOfMemoryError {
        if (capacity() > Integer.MAX_VALUE / 2) {
            throw new OutOfMemoryError("Array has max capacity");
        }
        int newCapacity = capacity() * 2;
        @SuppressWarnings("unchecked")
        E[] newArray = (E[])new Object[newCapacity];
        int index = 0;
        int copyIndex = head;
        while (index < size()) {
            newArray[index++] = array[copyIndex++];
            if (copyIndex == capacity()) {
                copyIndex = 0;
            }
        }
        int oldSize = size();     
        this.array = newArray;
        head = 0;
        tail = index;
        assert size() == oldSize;
    }
}
