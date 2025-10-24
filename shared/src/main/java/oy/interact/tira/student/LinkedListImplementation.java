package oy.interact.tira.student;

import java.util.NoSuchElementException;

import oy.interact.tira.util.LinkedListInterface;

public class LinkedListImplementation<E> implements LinkedListInterface<E> {
    private int size;
    private Node<E> head;
    private Node<E> tail;
    
    public LinkedListImplementation() {
        this.size = 0;
        this.head = null;
        this.tail = null;
    }

    @Override
    public void addFirst(E element) {
        Node<E> newNode = new Node<>(element);
        switch(size) {
            case 0:
                head = newNode;
                tail = newNode;            
                break;
            case 1:
                head = newNode;
                head.next = tail;
                tail.previous = head;
                break;
            default:
                newNode.link(null, head);
        }
        size++;
    }
    @Override
    public void addLast(E element) {
        Node<E> newNode = new Node<>(element);
        switch(size) {
            case 0:
                head = newNode;
                tail = newNode;            
                break;
            case 1:
                tail = newNode;
                head.next = tail;
                tail.previous = head;
                break;
            default:
                newNode.link(tail, null);
        }
        size++;
    }
    @Override
    public void add(int index, E element) throws IndexOutOfBoundsException {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
        if (index == 0) {
            addFirst(element);
            return;
        } else if (index == size) {
            addLast(element);
            return;
        }

        Node<E> currentNode;
        int middleIndex = (size - 1) / 2;
        if (index <= middleIndex) {
            int currentIndex = 0;
            currentNode = head;
            while (currentIndex < index) {
                currentNode = currentNode.next;
                currentIndex++;
            }
        } else {
            int currentIndex = size - 1;
            currentNode = tail;
            while (currentIndex > index) {
                currentNode = currentNode.previous;
                currentIndex--;
            }
        }

        Node<E> newNode = new Node<>(element);
        newNode.link(currentNode.previous, currentNode);

        size++;
    }
    @Override
    public E getFirst() throws NoSuchElementException {
        if (head == null) {
            throw new NoSuchElementException("List is empty");
        }
        return head.element;
    }
    @Override
    public E getLast() throws NoSuchElementException {
        if (tail == null) {
            throw new NoSuchElementException("List is empty");
        }
        return tail.element;
    }
    @Override
    public E get(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index " + index + " for list size " + size);
        }
        if (index == 0) {
            return getFirst();
        }
        if (index == size - 1) {
            return getLast();
        }

        Node<E> currentNode;
        int middleIndex = (size - 1) / 2;
        if (index <= middleIndex) {
            int currentIndex = 0;
            currentNode = head;
            while (currentIndex < index) {
                currentNode = currentNode.next;
                currentIndex++;
            }
        } else {
            int currentIndex = size - 1;
            currentNode = tail;
            while (currentIndex > index) {
                currentNode = currentNode.previous;
                currentIndex--;
            }
        }
        return currentNode.element;
    }
    @Override
    public int indexOf(E element) {
        // TODO
        return 0;
    }
    @Override
    public E removeFirst() throws NoSuchElementException {
        // TODO
        return null;
    }

    @Override
    public E removeLast() throws NoSuchElementException {
        // TODO
        return null;
    }
    @Override
    public boolean remove(E element) {
        // TODO
        return false;
    }

    @Override
    public E remove(int index) {
        // TODO
        return null;
    }
    @Override
    public int size() {
        // TODO
        return 0;
    }    
    @Override
    public void clear() {
        // TODO
        
    }
    @Override
    public void reverse() {
        // TODO
        
    }
    @Override
    public void reversedTo(LinkedListInterface<E> target) {
        // TODO
        
    }
    @Override
    public String toString() {
        // TODO
        return "toString() not implemented";
    }
    
    private static class Node<T> {
        T element;
        Node<T> previous = null;
        Node<T> next = null;

        public Node(T element) {
            this.element = element;
        }

        public void link(Node<T> leftNode, Node<T> rightNode) {
            if (rightNode != null) {
                rightNode.previous = this;
            }
            if (leftNode != null) {
                leftNode.next = this;
            }            
            this.previous = leftNode;
            this.next = rightNode;
        }
    }
}
