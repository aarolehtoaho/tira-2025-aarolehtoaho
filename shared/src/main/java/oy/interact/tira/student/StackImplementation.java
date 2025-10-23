package oy.interact.tira.student;

import oy.interact.tira.util.StackInterface;

public class StackImplementation<E> implements StackInterface<E> {
    private E[] array;
    private int top;

    private static final int DEFAULT_STACK_SIZE = 32;

    @SuppressWarnings("unchecked")
    public StackImplementation() {
        this.array = (E[])new Object[DEFAULT_STACK_SIZE];
        this.top = -1;
    }
    @SuppressWarnings("unchecked")
    public StackImplementation(int size) {
        this.array = (E[])new Object[size];
        this.top = -1;
    }

    @Override
    public int capacity() {
        return this.array.length;
    }
    @Override
    public void push(E element) throws OutOfMemoryError, NullPointerException {
        if (element == null) {
            //throw new NullPointerException("Element is null");
            throw new IllegalArgumentException("Element is null");
        }
        if (size() == capacity()) {
            reallocate();
        }
        this.array[++top] = element;
    }
    @Override
    public E pop() throws IllegalStateException {
        if (top == -1) {
            throw new IllegalStateException("Stack is empty");
        }
        E poppedElement = array[top];
        array[top] = null;
        top--;
        return poppedElement;
    }
    @Override
    public E peek() throws IllegalStateException {
        if (top == -1) {
            throw new IllegalStateException("Stack is empty");
        }
        return array[top];
    }
    @Override
    public int size() {
        return top + 1;
    }
    @Override
    public boolean isEmpty() {
        return top == -1;
    }
    @SuppressWarnings("unchecked")
    @Override
    public void clear() {
        this.array = (E[])new Object[DEFAULT_STACK_SIZE];
        this.top = -1;
    }
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        result.append('[');
        for (int i = 0; i < this.size(); i++) {
            result.append(this.array[i]);
            if (i != this.size() - 1) {
                result.append(", ");
            }
        }
        result.append(']');

        return result.toString();
    }

    private void reallocate() throws OutOfMemoryError {
        if (this.array.length > Integer.MAX_VALUE / 2) {
            throw new OutOfMemoryError("Array has max capacity");
        }
        int newSize = this.array.length * 2;
        @SuppressWarnings("unchecked")
        E[] newArray = (E[])new Object[newSize];
        for (int i = 0; i < this.array.length; i++) {
            newArray[i] = this.array[i];
        }
        this.array = newArray;
    }
}
