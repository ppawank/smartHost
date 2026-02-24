package com.programs;

import java.time.LocalDate;
import java.util.List;

public class Node {
    LocalDate key;
    List<Double> value;
    Node prev;
    Node next;

    public Node(LocalDate key, List<Double> value){
            this.key = key;
            this.value = value;
    }

}
