package com.teamwarrior.linkedlist;

public class SinglyLinkedList {
    private Node head;

    public void add(Node node) {
        if (head == null) {
            head = node;
            return;
        }
        Node currentNode = head;
        while (currentNode.getNextNode() != null) {
            currentNode = currentNode.getNextNode();
        }
        currentNode.setNextNode(node);
    }

    public void update(int data, int index) {
        Node node = findByIndex(index);
        if (node != null) {
            node.setData(data);
        }
    }

    public Node findByIndex(int index) {
        Node node = head;
        int count = 0;
        while (node.getNextNode() != null) {
            if (count == index) {
                return node;
            }
            node = node.getNextNode();
            count++;
        }
        return null;
    }

    public int findByValue(int data) {
        Node currentNode = head;
        while (currentNode != null) {
            if (currentNode.getData() == data) {
                return data;
            }
            currentNode = currentNode.getNextNode();
        }
        System.out.println("value " + data + " not found in the list");
        return -1;
    }

    public void delete(int index) {
        Node currentNode = head;
        Node previousNode = null;
        int counter = 0;
        while (currentNode != null) {
            if (counter == index) {
                if (previousNode != null) {
                    previousNode.setNextNode(currentNode.getNextNode());
                }
                return;
            }
            previousNode = currentNode;
            currentNode = currentNode.getNextNode();
            counter++;
        }
        System.out.println("index " + index + " is greater than the list size");
    }

    public int size() {
        Node node = head;
        int counter = 0;
        while (node != null) {
            node = node.getNextNode();
            counter++;
        }
        return counter;
    }

    public void sum() {
        Node node = head;
        int sum = 0;
        while (node != null) {
            sum = sum + node.getData();
            node = node.getNextNode();
        }
        System.out.println("sum of elements: " + sum);
    }

    public void maxElement() {
        Node node = head;
        int maxElement = node.getData();
        while (node != null) {
            if (node.getData() > maxElement) {
                maxElement = node.getData();
            }
            node = node.getNextNode();
        }
        System.out.println("Maximum element in the list: " + maxElement);
    }

    public void bubbleSort() {
        int length = size();
        for (int i = 0; i < length - 1; i++) {
            Node leftPointer = head;
            Node rightPointer = head.getNextNode();
            boolean swapped = false;
            for (int j = 0; j < length - i - 1; j++) {
                if (rightPointer == null) break;
                if (leftPointer.getData() > rightPointer.getData()) {
                    int temp = leftPointer.getData();
                    leftPointer.setData(rightPointer.getData());
                    rightPointer.setData(temp);
                    swapped = true;
                }
                leftPointer = rightPointer;
                rightPointer = rightPointer.getNextNode();
            }
            if (!swapped) {
                break;
            }
        }
    }

    public boolean isSorted() {
        Node node = head;
        while (node.getNextNode() != null) {
            if (node.getData() > node.getNextNode().getData()) {
                System.out.println("List is not sorted");
                return false;
            }
            node = node.getNextNode();
        }
        return true;
    }

    public SinglyLinkedList reverse() {
        SinglyLinkedList list = new SinglyLinkedList();
        int length = size();
        int leftPointer = 0;
        int rightPointer = length - 1;
        while (leftPointer < rightPointer) {
            Node leftNode = findByIndex(leftPointer);
            Node rightNode = findByIndex(rightPointer);
            int temp = leftNode.getData();
            leftNode.setData(rightNode.getData());
            rightNode.setData(temp);
            leftPointer++;
            rightPointer--;
        }
        return this;
    }

    public Node findMiddle() {
        Node slowPointer = head;
        Node fastPointer = head;
        while (slowPointer != null && fastPointer != null && fastPointer.getNextNode() != null) {
            slowPointer = slowPointer.getNextNode();
            fastPointer = fastPointer.getNextNode().getNextNode();
        }
        if (slowPointer != null) {
            return slowPointer;
        }
        return null;
    }

    public boolean hasCycle() {
        Node slowPointer = head;
        Node fastPointer = head;
        while (slowPointer != null && fastPointer != null && fastPointer.getNextNode() != null) {
            slowPointer = slowPointer.getNextNode();
            fastPointer = fastPointer.getNextNode().getNextNode();
            if (slowPointer == fastPointer) {
                return true;
            }
        }
        return false;
    }

    public Node detectCycleStart() {
        Node slowPointer = head;
        Node fastPointer = head;
        while (slowPointer != null && fastPointer != null && fastPointer.getNextNode() != null) {
            slowPointer = slowPointer.getNextNode();
            fastPointer = fastPointer.getNextNode().getNextNode();
            if (slowPointer == fastPointer) {
                Node entryPointer = head;
                while (entryPointer != slowPointer) {
                    entryPointer = entryPointer.getNextNode();
                    slowPointer = slowPointer.getNextNode();
                }
                return entryPointer;
            }
        }
        return null;
    }

    public void removeDuplicates() {
        Node node = head;
        while (node != null && node.getNextNode() != null) {
            if (node.getData() == node.getNextNode().getData()) {
                node.setNextNode(node.getNextNode().getNextNode());
            } else {
                node = node.getNextNode();
            }
        }
    }

    public Node removeNthFromEnd(int n) {
        if (n <= 0) {
            return head;
        }
        Node dummyNode = new Node(0, head);
        Node fast = dummyNode;
        Node slow = dummyNode;

        for (int i = 0; i < n; i++) {
            if (fast.getNextNode() == null) {
                return head;
            }
            fast = fast.getNextNode();
        }

        while (fast.getNextNode() != null) {
            fast = fast.getNextNode();
            slow = slow.getNextNode();
        }
        slow.setNextNode(slow.getNextNode().getNextNode());
        head = dummyNode.getNextNode();
        return head;
    }

    private int lengthOf(Node node) {
        int length = 0;
        Node currentNode = node;
        while (currentNode != null) {
            length++;
            currentNode = currentNode.getNextNode();
        }
        return length;
    }

    public void print() {
        Node node = head;
        System.out.print("head --> ");
        while (node != null) {
            System.out.print(node.getData() + " ");
            node = node.getNextNode();
        }
        System.out.print("---> tail");
    }
}
