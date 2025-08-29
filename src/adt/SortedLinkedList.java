/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author yys87
 */
package adt;


public class SortedLinkedList<T extends Comparable<T>> implements SortedListInterface<T>{
    
    private int numberOfEntries;
    private Node firstNode;
    
    public SortedLinkedList(){
        firstNode = null;
        numberOfEntries = 0;
    }
    
    @Override
    public boolean add(T newEntry) {
       Node newNode = new Node(newEntry);
       Node nodeBefore = null;
       Node currentNode = firstNode;
       while(currentNode != null && newEntry.compareTo(currentNode.data)>0){
           nodeBefore = currentNode;
           currentNode = currentNode.next;
       }
       if(isEmpty() || (nodeBefore == null)){
           newNode.next = firstNode;
           firstNode = newNode;
       }else {
           newNode.next = currentNode;
           nodeBefore.next = newNode;
       }
       numberOfEntries++;
       return true;
    }

    @Override
    public void clear() {
        firstNode = null;
        numberOfEntries = 0;
    }
    
    private Node search(Node node, T anEntry) {
        Node currentNode = firstNode;
        Node returnNode;
        //Found
        if (anEntry.compareTo(currentNode.data) == 0) {
            return returnNode = currentNode;
            //Not found
        } else if (currentNode.data.compareTo(anEntry) < 0) {
            return returnNode = null;
        } else {
            //Not yet end not yet found
            return returnNode = search(currentNode.next, anEntry);
        }
    }
    @Override
    public T getData(int position) {
        Node currentNode = firstNode;
      
        for (int i = 0; i < position && currentNode != null; i++) {
            currentNode = currentNode.next;
        }
        if (currentNode == null) {
        throw new IndexOutOfBoundsException("Index out of bounds: " + position);
    }
        return currentNode.data;
    }
    
    @Override
    public boolean remove(int position){
        Node currentNode = firstNode;

        for (int i = 0; i < position && currentNode != null; i++) {
            currentNode = currentNode.next;
            if(currentNode == null){
                return false;
            }
        }
        if (currentNode == firstNode) {
            firstNode = firstNode.next;

        } else {
            Node nodeBefore = currentNode;
            nodeBefore.next = currentNode.next;

        }
        numberOfEntries--;
        return true;
    }
    
    @Override
    public T retrive(T anEntry){
        Node theNode = search(firstNode, anEntry);
        return theNode.data;
    }
    
    @Override
    public int getNumberOfEntries() {
        
        return numberOfEntries;
    }

    @Override
    public boolean isEmpty() {
        boolean result;

        result = numberOfEntries == 0;

        return result;
        
    }

    @Override
    public boolean remove(T anEntry) {
        if (firstNode == null) {
            return false;
        } else {
            Node nodeBefore = null;
            Node currentNode = firstNode;
            while (currentNode != null && anEntry.compareTo(currentNode.data) > 0) {
                nodeBefore = currentNode;
                currentNode = currentNode.next;
            }
            if (anEntry.equals(currentNode.data)) {
                if (currentNode == firstNode) {
                    firstNode = firstNode.next;

                } else {
                    nodeBefore.next = currentNode.next;

                }
                numberOfEntries--;
                return true;
            }
        }
        return false;
        
    }
 
    @Override
    public boolean contains(T anEntry) {
        boolean found = false;
        
        Node tempNode = firstNode;
        
        while(!found && (tempNode != null)){
            if(anEntry.compareTo(tempNode.data) <= 0){
                found = true;
            }else {
                tempNode = tempNode.next;
            }
        }
        if(tempNode != null && tempNode.data.equals(anEntry)){
            return true;
        }else{
            return false;
        }
        
    }

    @Override
    public boolean replace(int anEntryIndex, T entry) {
        Node currentNode = firstNode;
        for (int i = 0; i < anEntryIndex && currentNode != null; i++) {
            currentNode = currentNode.next;
                  if(currentNode == null){
                return false;
            }
        }
        if (currentNode == firstNode) {
            firstNode.data = entry;
        }
        else {
            currentNode.data = entry;
        }
        return true;
    }


    private class Node {

    private T data;
    private Node next;

    private Node(T data) {
      this.data = data;
      this.next = null;
    }

    private Node(T data, Node next) {
      this.data = data;
      this.next = next;
    }
  }
}
