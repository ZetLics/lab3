import java.util.*;

public class Yuio {
    
    static class SinglyLinkedList {
        private static class Node {
            int data;
            Node next;
            Node(int data) { this.data = data; this.next = null; }
        }
        
        private Node head;
        private int size;
        
        public SinglyLinkedList() { head = null; size = 0; }
        
        public void addFirst(int data) {
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
            size++;
        }
        
        public void addLast(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
            } else {
                Node current = head;
                while (current.next != null) {
                    current = current.next;
                }
                current.next = newNode;
            }
            size++;
        }
        
        public void removeFirst() {
            if (head != null) {
                head = head.next;
                size--;
            }
        }
        
        public void removeLast() {
            if (head == null) return;
            if (head.next == null) {
                head = null;
            } else {
                Node current = head;
                while (current.next.next != null) {
                    current = current.next;
                }
                current.next = null;
            }
            size--;
        }
        
        public void remove(int data) {
            if (head == null) return;
            if (head.data == data) {
                head = head.next;
                size--;
                return;
            }
            Node current = head;
            while (current.next != null) {
                if (current.next.data == data) {
                    current.next = current.next.next;
                    size--;
                    return;
                }
                current = current.next;
            }
        }
        
        public boolean contains(int data) {
            Node current = head;
            while (current != null) {
                if (current.data == data) return true;
                current = current.next;
            }
            return false;
        }
        
        public int size() { return size; }
        
        public boolean isEmpty() { return head == null; }
        
        public void display() {
            Node current = head;
            while (current != null) {
                System.out.print(current.data + " ");
                current = current.next;
            }
            System.out.println();
        }
        
        public void clear() { head = null; size = 0; }
    }

    static class DoublyLinkedList {
        private static class Node {
            int data;
            Node prev, next;
            Node(int data) { this.data = data; this.prev = null; this.next = null; }
        }
        
        private Node head, tail;
        private int size;
        
        public DoublyLinkedList() { head = null; tail = null; size = 0; }
        
        public void addFirst(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = tail = newNode;
            } else {
                newNode.next = head;
                head.prev = newNode;
                head = newNode;
            }
            size++;
        }
        
        public void addLast(int data) {
            Node newNode = new Node(data);
            if (tail == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
            size++;
        }
        
        public void add(int index, int data) {
            if (index < 0 || index > size) throw new IndexOutOfBoundsException();
            if (index == 0) addFirst(data);
            else if (index == size) addLast(data);
            else {
                Node newNode = new Node(data);
                Node current = head;
                for (int i = 0; i < index; i++) current = current.next;
                newNode.prev = current.prev;
                newNode.next = current;
                current.prev.next = newNode;
                current.prev = newNode;
                size++;
            }
        }
        
        public void removeFirst() {
            if (head == null) return;
            if (head == tail) {
                head = tail = null;
            } else {
                head = head.next;
                head.prev = null;
            }
            size--;
        }
        
        public void removeLast() {
            if (tail == null) return;
            if (head == tail) {
                head = tail = null;
            } else {
                tail = tail.prev;
                tail.next = null;
            }
            size--;
        }
        
        public void remove(int data) {
            Node current = head;
            while (current != null) {
                if (current.data == data) {
                    if (current == head) removeFirst();
                    else if (current == tail) removeLast();
                    else {
                        current.prev.next = current.next;
                        current.next.prev = current.prev;
                        size--;
                    }
                    return;
                }
                current = current.next;
            }
        }
        
        public void removeByIndex(int index) {
            if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
            if (index == 0) removeFirst();
            else if (index == size - 1) removeLast();
            else {
                Node current = head;
                for (int i = 0; i < index; i++) current = current.next;
                current.prev.next = current.next;
                current.next.prev = current.prev;
                size--;
            }
        }
        
        public boolean contains(int data) {
            Node current = head;
            while (current != null) {
                if (current.data == data) return true;
                current = current.next;
            }
            return false;
        }
        
        public int get(int index) {
            if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
            Node current = head;
            for (int i = 0; i < index; i++) current = current.next;
            return current.data;
        }
        
        public int getFirst() {
            if (head == null) throw new NoSuchElementException();
            return head.data;
        }
        
        public int getLast() {
            if (tail == null) throw new NoSuchElementException();
            return tail.data;
        }
        
        public int size() { return size; }
        
        public boolean isEmpty() { return head == null; }
        
        public void display() {
            Node current = head;
            while (current != null) {
                System.out.print(current.data + " ");
                current = current.next;
            }
            System.out.println();
        }
        
        public void displayReverse() {
            Node current = tail;
            while (current != null) {
                System.out.print(current.data + " ");
                current = current.prev;
            }
            System.out.println();
        }
        
        public void clear() { head = null; tail = null; size = 0; }
    }

    static class CircularLinkedList {
        private static class Node {
            int data;
            Node next;
            Node(int data) { this.data = data; this.next = null; }
        }
        
        private Node last;
        private int size;
        
        public CircularLinkedList() { last = null; size = 0; }
        
        public void addFirst(int data) {
            Node newNode = new Node(data);
            if (last == null) {
                last = newNode;
                last.next = last;
            } else {
                newNode.next = last.next;
                last.next = newNode;
            }
            size++;
        }
        
        public void addLast(int data) {
            addFirst(data);
            last = last.next;
        }
        
        public void removeFirst() {
            if (last == null) return;
            if (last.next == last) {
                last = null;
            } else {
                last.next = last.next.next;
            }
            size--;
        }
        
        public void removeLast() {
            if (last == null) return;
            if (last.next == last) {
                last = null;
            } else {
                Node current = last.next;
                while (current.next != last) current = current.next;
                current.next = last.next;
                last = current;
            }
            size--;
        }
        
        public void remove(int data) {
            if (last == null) return;
            if (last.next == last && last.data == data) {
                last = null;
                size--;
                return;
            }
            Node current = last.next;
            Node prev = last;
            do {
                if (current.data == data) {
                    if (current == last) last = prev;
                    prev.next = current.next;
                    size--;
                    return;
                }
                prev = current;
                current = current.next;
            } while (current != last.next);
        }
        
        public boolean contains(int data) {
            if (last == null) return false;
            Node current = last.next;
            do {
                if (current.data == data) return true;
                current = current.next;
            } while (current != last.next);
            return false;
        }
        
        public boolean find(int data) { return contains(data); }
        
        public int size() { return size; }
        
        public boolean isEmpty() { return last == null; }
        
        public void display() {
            if (last == null) {
                System.out.println("Список пуст");
                return;
            }
            Node current = last.next;
            do {
                System.out.print(current.data + " ");
                current = current.next;
            } while (current != last.next);
            System.out.println();
        }
        
        public void clear() { last = null; size = 0; }
        
        public void rotate() {
            if (last != null) last = last.next;
        }
        
        public boolean findCycle() { return last != null; }
        
        public CircularLinkedList[] splitIntoTwo() {
            CircularLinkedList list1 = new CircularLinkedList();
            CircularLinkedList list2 = new CircularLinkedList();
            if (last == null) return new CircularLinkedList[]{list1, list2};
            int mid = size / 2;
            Node current = last.next;
            for (int i = 0; i < mid; i++) {
                list1.addLast(current.data);
                current = current.next;
            }
            for (int i = mid; i < size; i++) {
                list2.addLast(current.data);
                current = current.next;
            }
            return new CircularLinkedList[]{list1, list2};
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Тест односвязного списка ===");
        SinglyLinkedList sll = new SinglyLinkedList();
        sll.addFirst(15);
        sll.addLast(25);
        sll.addFirst(10);
        sll.addLast(30);
        sll.addFirst(5);
        System.out.print("Список: ");
        sll.display();
        sll.remove(25);
        System.out.print("Без 25: ");
        sll.display();
        System.out.println("Есть 15? " + sll.contains(15));
        System.out.println("Есть 40? " + sll.contains(40));
        
        System.out.println("\n=== Тест двусвязного списка ===");
        DoublyLinkedList dll = new DoublyLinkedList();
        dll.addFirst(400);
        dll.addFirst(300);
        dll.addFirst(200);
        dll.addLast(500);
        dll.add(2, 350);
        System.out.print("Список: ");
        dll.display();
        dll.remove(350);
        System.out.print("Без 350: ");
        dll.display();
        dll.removeByIndex(1);
        System.out.print("Без индекса 1: ");
        dll.display();
        System.out.print("Обратно: ");
        dll.displayReverse();
        System.out.println("Первый: " + dll.getFirst());
        System.out.println("Последний: " + dll.getLast());
        
        System.out.println("\n=== Тест циклического списка ===");
        CircularLinkedList cll = new CircularLinkedList();
        cll.addFirst(50);
        cll.addLast(75);
        cll.addFirst(25);
        cll.addLast(100);
        cll.addLast(125);
        System.out.print("Список: ");
        cll.display();
        cll.rotate();
        System.out.print("После сдвига: ");
        cll.display();
        cll.remove(100);
        System.out.print("Без 100: ");
        cll.display();
        System.out.println("Цикл есть? " + cll.findCycle());
        System.out.println("Найти 75: " + cll.find(75));
        System.out.println("Найти 200: " + cll.find(200));
        
        System.out.println("\n=== Разделение циклического ===");
        CircularLinkedList[] parts = cll.splitIntoTwo();
        System.out.print("Часть 1: ");
        parts[0].display();
        System.out.print("Часть 2: ");
        parts[1].display();
    }
}