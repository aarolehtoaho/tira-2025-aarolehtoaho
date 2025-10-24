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
                head = newNode;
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
                tail = newNode;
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

        Node<E> targetNode = getNode(index);
        Node<E> newNode = new Node<>(element);
        newNode.link(targetNode.previous, targetNode);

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
        return getNode(index).element;
    }
    @Override
    public int indexOf(E element) {
        Node<E> currentNode = head;
        int index = 0;
        while (currentNode != null) {
            if (currentNode.sameElement(element)) {
                return index;
            }
            currentNode = currentNode.next;
            index++;
        }
        return -1;
    }
    @Override
    public E removeFirst() throws NoSuchElementException {
        E removedElement = null;
        if (head != null) {
            removedElement = head.element;
        }

        switch(size) {
            case 0:
                throw new NoSuchElementException("List is empty");
            case 1:
                head = null;
                tail = null;
                break;
            default:
                Node<E> newHead = head.next;
                head.unlink();
                head = newHead;
        }
        size--;
        return removedElement;
    }

    @Override
    public E removeLast() throws NoSuchElementException {
        E removedElement = null;
        if (tail != null) {
            removedElement = tail.element;
        }

        switch(size) {
            case 0:
                throw new NoSuchElementException("List is empty");
            case 1:
                head = null;
                tail = null;
                break;
            default:
                Node<E> newTail = tail.previous;
                tail.unlink();
                tail = newTail;
        }
        size--;
        return removedElement;
    }
    @Override
    public boolean remove(E element) {
        if (head == null) {
            throw new NoSuchElementException("List is empty");
        }

        Node<E> currentNode = head;
        while (currentNode != null) {
            if (currentNode.sameElement(element)) {
                if (currentNode.previous == null) {
                    head = currentNode.next;
                }
                if (currentNode.next == null) {
                    tail = currentNode.previous;
                }
                currentNode.unlink();
                size--;
                return true;
            }
            currentNode = currentNode.next;
        }
        return false;
    }

    @Override
    public E remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index " + index + " for size " + size);
        }
        if (index == 0) {
            return removeFirst();
        }
        if (index == size - 1) {
            return removeLast();
        }

        Node<E> nodeToRemove = getNode(index);
        E element = nodeToRemove.element;
        nodeToRemove.unlink();
        size--;
        return element;
    }
    @Override
    public int size() {
        return size;
    }    
    @Override
    public void clear() {
        this.size = 0;        
        this.head = null;
        this.tail = null;
    }
    @Override
    public void reverse() {
        if (size <= 1) {
            return;
        }
        Node<E> currentNode = head;
        Node<E> nextNode = currentNode.next;
        while (true) {
            currentNode.next = currentNode.previous;
            currentNode.previous = nextNode;

            if (nextNode == null) {
                break;
            }
            currentNode = nextNode;
            nextNode = nextNode.next;
        }
        tail = head;
        head = currentNode;
    }
    @Override
    public void reversedTo(LinkedListInterface<E> target) {
        target.clear();
        Node<E> currentNode = head;
        while (currentNode != null) {
            target.addFirst(currentNode.element);
            currentNode = currentNode.next;
        }
    }
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        result.append('[');
        Node<E> currentNode = head;
        while (currentNode != null) {
            result.append(currentNode.element);
            currentNode = currentNode.next;
            if (currentNode != null) {
                result.append(", ");
            }
        }
        result.append(']');

        return result.toString();
    }
    
    private Node<E> getNode(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
        if (index == 0) {
            return head;
        }
        if (index == size - 1) {
            return tail;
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
        return currentNode;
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
        public void unlink() throws IllegalStateException {
            Node<T> leftNode = this.previous;
            Node<T> rightNode = this.next;
            if (leftNode == null && rightNode == null) {
                throw new IllegalStateException("List has only 1 node");
            }
            if (leftNode == null && rightNode != null) {
                rightNode.previous = null;
                return;
            }
            if (leftNode != null && rightNode == null) {
                leftNode.next = null;
                return;
            }
            leftNode.next = rightNode;
            rightNode.previous = leftNode;
        }
        public boolean sameElement(T other) {
            if (this.element == null) {
                return other == null;
            }
            return this.element.equals(other);
        }
    }
}
