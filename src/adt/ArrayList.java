/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adt;

import java.io.Serializable;
import java.util.Arrays;

/**
 *
 * @author ng jun yong
 * @param <T>
 */
public class ArrayList<T> implements ListInterface<T>, Serializable {
     
    private T[] array;
    private int numberOfEntries;
    private static final int DEFAULT_CAPACITY = 10;
    
    public ArrayList(){
        // if call no parameter constructor,
        // then create default size array
        this(DEFAULT_CAPACITY);
    }
    
    public ArrayList(int initialCapacity){
        numberOfEntries = 0;
        array = (T[]) new Object[initialCapacity];
    }
    
    @Override
    public boolean add(T newEntry){
        if (isFull()) {
            doubleArray();
        }
        array[numberOfEntries] = newEntry;
        numberOfEntries++;
        return true;
    }
    
    @Override 
    public boolean insert(int index, T newEntry){
        /**
         * @param index an integer that specifies the 
         * desired index of array
        */
        // if array is full, then increase the size of array,
        // then add new element
        if (isFull()) {
            doubleArray();
        }
        if (validateIndex(index)) {
            // call makeRoom() to shift right elements inside array
            // array[index] become empty
            makeRoom(index);
            // assign newEntry to this index in array
            array[index] = newEntry;
            numberOfEntries++;
        }else{
            return false;
        }
        return true;
    }
    
    @Override
    public T remove(int index){
        T result = null;
        
        if (validateIndex(index)) {
            // result point to selected array index
            result = array[index];
            if (index == numberOfEntries - 1) {
                // if is last element, 
                // then make last index become null
                // maunally release unused space
                array[index] = null;
            } else {
                removeGap(index);
            }
            numberOfEntries--;
        }
        return result;
    }
    
    @Override
    public void clear(){
        for (int i = 0; i < numberOfEntries; i++) {
            array[i] = null;
        }
        numberOfEntries = 0;
    }
    
    @Override
    public boolean replace(int index, T newEntry){
        if (validateIndex(index)) {
            array[index] = newEntry;
        } else {
            return false;
        }
        return true;
    }
    
    @Override
    public T getEntry(int index){
        T result = null;
        
        if (validateIndex(index)) {
            result = array[index];
        }
        return result;
    }
    
    @Override
    public boolean contains(T anEntry){
        for (int i = 0; i < numberOfEntries; i++) {
            if (anEntry.equals(array[i])) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public int getNumberOfEntries(){
        return numberOfEntries;
    }
    
    @Override
    public boolean isEmpty(){
        return numberOfEntries == 0;
    }
    
    @Override
    public boolean isFull(){
        return numberOfEntries == array.length;
    }
    
    @Override
    public int size(){
        return array.length;
    }
    
    @Override
    public String toString(){
        String outputStr = "";
        for (int i = 0; i < numberOfEntries; i++) {
            outputStr += i + ": " + array[i] + "\n";
        }
        return outputStr;
    }
    
    private void doubleArray(){
        // oldArray point to the current array
        T[] oldArray = array;
        
        // create new array with double up
        // the size of oldArray
        array = (T []) new Object[2 * oldArray.length];
        
        // copy all items from oldArray to current array
        for (int i = 0; i < numberOfEntries; i++) {
            array[i] = oldArray[i];
        }
        // System.arraycopy(oldArray, 0, array, 0, numberOfEntries);
    }
    
    private void makeRoom(int index){
        // if numberOfEntries = 5, index = 3
        // 1. array[5] = array[4]
        // 2. array[4] = array[3]
        // 3. i = 3, stop here
        for (int i = numberOfEntries; i > index; i--) {
            array[i] = array[i - 1];
        }
        // System.arraycopy(array, index, array, index + 1, numberOfEntries - index);
    }
    
    private void removeGap(int index){
        // System.arraycopy(array, index + 1, array, index, numberOfEntries - index - 1);
        // if numberOfEntries = 5, index = 3
        // 1. array[3] = array[4]
        // 2. array[4] = array[5]
        // 3. i = 4, numberOfEntries - 1 = 4, stop here
        for (int i = index; i < numberOfEntries - 1; i++) {
            array[i] = array[i + 1];
        }
        array[numberOfEntries - 1] = null;
    }
    
    private boolean validateIndex(int index){
        return (index >= 0) && (index < numberOfEntries);
    }

    @Override
    public int hashCode() {
        int hash = 3;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ArrayList<T> other = (ArrayList<T>) obj;
        return Arrays.deepEquals(this.array, other.array);
    }
}
