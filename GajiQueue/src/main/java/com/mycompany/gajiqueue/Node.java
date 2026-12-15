/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.gajiqueue;

/**
 *
 * @author bill
 */
public class Node {
    private Pegawai data;
    private Node next;

    public Node() {
    }

    public Node(Pegawai data) {
        this.data = data;
        this.next = null;
    }

    public Pegawai getData() {
        return data;
    }

    public Node getNext() {
        return next;
    }

    public void setData(Pegawai data) {
        this.data = data;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}
