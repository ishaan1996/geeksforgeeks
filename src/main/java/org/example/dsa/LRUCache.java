package org.example.dsa;

import java.util.HashMap;

class Node {
    int key;
    int value;
    Node next;
    Node prev;
    Node(int k, int v) {
        key = k;
        value = v;
        next = null;
        prev = null;
    }
}

public class LRUCache {
    int cap;
    Node head;
    Node tail;
    HashMap<Integer, Node> cacheMap;

    LRUCache(int c) {
        cap = c;
        cacheMap = new HashMap<>();
        head = new Node(-1, -1);
        tail = new Node(-1, -1);
        head.next = tail;
        tail.prev = head;
    }

    int get(int k) {
        if(!cacheMap.containsKey(k)) {
            return -1;
        }
        Node node = cacheMap.get(k);
        remove(node);
        add(node);
        return node.value;
    }

    void put(int k, int v) {
        if(cacheMap.containsKey(k)) {
            Node oldNode = cacheMap.get(k);
            remove(oldNode);
        }
        Node newNode = new Node(k, v);
        cacheMap.put(k, newNode);
        add(newNode);

        if(cacheMap.size() > cap) {
            Node lastNode = tail.prev;
            remove(lastNode);
            cacheMap.remove(lastNode.key);
        }
        return;
    }

    private void add(Node node) {
        Node nextNode = head.next;
        head.next = node;
        node.prev = head;
        node.next = nextNode;
        nextNode.prev = node;
        return;
    }

    private void remove(Node node) {
        Node prevNode = node.prev;
        Node nextNode = node.next;
        prevNode.next = nextNode;
        nextNode.prev = prevNode;
        return;
    }

    static void main() {
        LRUCache l = new LRUCache(2);
        l.put(1,1);
        l.put(2,2);
        System.out.println(l.get(1));
        l.put(3,3);
        System.out.println(l.get(2));
        l.put(4,4);
        System.out.println(l.get(1));
        System.out.println(l.get(3));
        System.out.println(l.get(4));
    }
}