/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.gajiqueue;

/**
 *
 * @author bill
 */
public class PegawaiQueue {
    
    private Node head;
    private Node tail;

    public PegawaiQueue() {
        head = null;
        tail = null;
    }

    public PegawaiQueue(Node head, Node tail) {
        this.head = head;
        this.tail = tail;
    }

    public Node getHead() {
        return head;
    }

    public void setHead(Node head) {
        this.head = head;
    }

    public Node getTail() {
        return tail;
    }

    public void setTail(Node tail) {
        this.tail = tail;
    }
    
    public void enqueue(Pegawai data) {
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            tail = newNode;
        }else{
            tail.setNext(newNode);
            tail = newNode;
        }
    }
    
    public void dequeue(){
        Node deleteNode;
        if(head == null){
            deleteNode = null;
        } else if(head == tail){
            deleteNode = head;
            head = null;
            tail = null;
            deleteNode.setNext(null);
        }else{
            deleteNode = head;
            head = head.getNext();
            deleteNode.setNext(null);
        }
    }
    
    public double maxGaji(){
        if(head == null){
            return 0;
        }
        
        double max = head.getData().hitTotal();
        Node current = head;
        while(current != null){
            if(current.getData().hitTotal() > max){
                max = current.getData().hitTotal();
            }
            current = current.getNext();
        }
        return max;
    }
    
    public double minGaji(){
        if(head == null){
            return 0;
        }
        
        double min = head.getData().hitTotal();
        Node current = head;
        while(current != null){
            if(current.getData().hitTotal() < min){
                min = current.getData().hitTotal();
            }
            current = current.getNext();
        }
        return min;
    }
    
    public double avgGaji(){
        if(head == null){
            return 0;
        }
        
        double total = 0;
        int count = 0;
        Node current = head;
        
        while(current != null){
            total += current.getData().hitTotal();
            count++;
            current = current.getNext();
        }
        return total/count;
    }
}
