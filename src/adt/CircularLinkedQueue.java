/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adt;

import java.util.Iterator;

/**
 *
 * @author ng jun yong
 * @param <T>
 */
public class CircularLinkedQueue<T> implements QueueInterface<T>{
    private Node lastNode;
    private int count;
    
    public CircularLinkedQueue(){
        lastNode = null;
        count = 0;
    }

    @Override
    public Iterator<T> getIterator() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    private class Node{
        T data;
        Node next;
        
        public Node(T data){
            this.data = data;
        }
        
        public Node(T data, Node next){
            this.data = data;
            this.next = next;
        }
    }
    
    @Override
    public void enqueue(T newEntry){
        Node newNode = new Node(newEntry, null);
        if (isEmpty()) {
            newNode.next = newNode;
        }else{
            newNode.next = lastNode.next;
            lastNode.next = newNode;
        }
        lastNode = newNode;
        count++;
    }
    
    @Override
    public T dequeue(){
        T frontEntry = null;
        if (!isEmpty()) {
            frontEntry = getFront();
            if (lastNode.next == lastNode) {
                lastNode.next = null;
            } else {
                lastNode.next = lastNode.next.next;
            }
        }
        count--;
        return frontEntry;
    }
    
    @Override
    public T getFront(){
        T frontData = null;
        if (!isEmpty()) {
            frontData = lastNode.next.data;
        }
        return frontData;
    }
    
    @Override
    public boolean isEmpty(){
      return lastNode == null;
    }

    @Override
    public void clear(){
        lastNode = null;
    }

    @Override
    public String toString(int max) {
        String ouputString = "";
        if (!isEmpty()) {
            Node temp = lastNode;
            int counter = 0;
            do {
                ouputString += String.format("%-4s %s", (counter + 1)+ ". ", temp.next.data);
                temp = temp.next;
                counter++;
            } while (temp != lastNode && counter < max);
        }
        return ouputString;
    }
    
    @Override
    public int getSize(){
        return count;
    }
    
    @Override
    public T[] toArray(T[] array){
        if (!isEmpty()) {
            Node temp = lastNode;
            int counter = 0;
            do {
                array[counter] = temp.next.data;
                temp = temp.next;
                counter++;
            } while (temp != lastNode);
        }
        return array;
    }
}
