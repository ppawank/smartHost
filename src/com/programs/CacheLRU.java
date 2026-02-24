package com.programs;

import java.time.LocalDate;
import java.util.*;

public class CacheLRU {
    int capacity;
    Map<LocalDate, Node> cacheMap;
    Node head;
    Node tail;

    public CacheLRU(int capacity) {
        this.capacity = capacity;
        cacheMap = new HashMap<LocalDate,Node>(capacity);
        head=new Node(LocalDate.now(), Collections.emptyList());
        tail=new Node(LocalDate.now(), Collections.emptyList());
        head.next=tail;
        tail.prev=head;
    }


    public void put(LocalDate key,List<Double> value){
        if(cacheMap.containsKey(key)){
            Node node= cacheMap.get(key);
            node.value=value;
            removeNode(node);
            insertAtFront(node);
        }else{
            if(cacheMap.size()==capacity){
                Node lru=tail.prev;
                removeNode(lru);
                cacheMap.remove(lru.key);
            }
            Node newNode= new Node(key,value);
            insertAtFront(newNode);
            cacheMap.put(key,newNode);
        }
    }

    public List<Double> get(LocalDate key){
        if(cacheMap.containsKey(key)){
            Node node= cacheMap.get(key);
            removeNode(node);
            insertAtFront(node);
            return node.value;
        }else{
            return Collections.emptyList();
        }
    }

    public void removeNode(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public void insertAtFront(Node node){
        node.next=head.next;
        node.prev=head;
        head.next.prev=node;
        head.next=node;
    }


}
