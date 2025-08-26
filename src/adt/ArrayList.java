/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adt;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/**
 *
 * @author ng jun yong
 * @param <T>
 */
// <T extends Comparable<? super T>> can compare the T itself or its supertypes
public class ArrayList<T extends Comparable<? super T>> implements ListInterface<T> {
     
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
        array = (T[]) new Comparable[initialCapacity];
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
            return true;
        }
        return false;
    }
    
    @Override
    public T remove(int index){
        T result = null;
        
        if (validateIndex(index)) {
            // result point to selected array index
            result = array[index];
            /* 
            release element version
            if (index == numberOfEntries - 1) {
                // if is last element, 
                // then make last index become null
                // maunally release unused space
                array[index] = null;
            } else {
                removeGap(index);
            }
            */
            if (numberOfEntries > 1 && index != numberOfEntries - 1) {
                // if not the only element and not the end element of array
                // only remove middle element in array will call removeGap()
                removeGap(index);
            }
            numberOfEntries--;
        }
        return result;
    }
    
    @Override
    public void clear(){
        /*
        Time complexity: O(n), suitable for large array or objects, improve memory efficiency
        at the cost of a linear-time operation.
        for (int i = 0; i < numberOfEntries; i++) {
            array[i] = null;
        }
        */
        // directly set numberOfEntries, Time complexity: O(1)
        numberOfEntries = 0;
    }
    
    @Override
    public boolean replace(int index, T newEntry){
        if (validateIndex(index)) {
            array[index] = newEntry;
            return true;
        }
        return false;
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
        /*
        Iterative implementation of contains
        for (int i = 0; i < numberOfEntries; i++) {
            if (anEntry.equals(array[i])) {
                return true;
            }
        }
        return false;
        */
        
        // Recursive implementation of contains
        return containsRecursive(anEntry, 0);
    }
    
    private boolean containsRecursive(T anEntry, int index){
        if (index == numberOfEntries) {
            return false;
        }
        if (array[index] != null && anEntry.compareTo(array[index]) == 0) {
            return true;
        }
        return containsRecursive(anEntry, index + 1);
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
    public String toString(){
        String outputStr = "";
        /*
        for (int i = 0; i < numberOfEntries; i++) {
            outputStr += i + ": " + array[i] + "\n";
        }
        */
        // Recursive implementation of toString (alternative to the iterative loop version above)
        outputStr = toStringRecursive(outputStr, 0);
        return outputStr;
    }
    
    private String toStringRecursive(String outputStr, int index){
        if (index == numberOfEntries) { // stop when reaching the last entry
            return outputStr;
        }
        if (array[index] != null) {  // Append non-null entries to output
            outputStr += index + ": " + array[index] + "\n";
        }
        return toStringRecursive(outputStr, index + 1); // move to the next index
    }
    
    private void doubleArray(){
        // oldArray point to the current array
        T[] oldArray = array;
        
        // create new array with double up
        // the size of oldArray
        array = (T []) new Comparable[2 * oldArray.length];
        doubleArrayRecursive(oldArray, 0);
        /*
        iterative loop version: copy all items from oldArray to current array
        for (int i = 0; i < numberOfEntries; i++) {
            array[i] = oldArray[i];
        }
        */
        
        // Alternative (faster, uses native code):
        // System.arraycopy(oldArray, 0, array, 0, numberOfEntries);
    }
    
    private void doubleArrayRecursive(T[] originalArray, int index){
        if (index == numberOfEntries) {
            return;
        }
        array[index] = originalArray[index]; // copy elements
        doubleArrayRecursive(originalArray, index + 1); // recursive step
    }
    
    private void makeRoom(int index){
        // if numberOfEntries = 5, index = 3
        // 1. array[5] = array[4]
        // 2. array[4] = array[3]
        // 3. i = 3, stop here
        /*
        Iterative implementation
        for (int i = numberOfEntries; i > index; i--) {
            array[i] = array[i - 1];
        }
        */
        
        /*
            Recursive implementation of shifting elements to make room.
            The recursion goes all the way to the end, 
            then shifts elements backward as the stack unwinds.
        */
        // Example: if index = 3, numberOfEntries = 5
        // Step 1: makeRoom(3) calls makeRoom(4)
        // Step 2: makeRoom(4) calls makeRoom(5)
        // Step 3: makeRoom(5) -> index == numberOfEntries, so return
        // Step 4: Back to makeRoom(4), execute array[5] = array[4]
        // Step 5: Back to makeRoom(3), execute array[4] = array[3]
        if (index == numberOfEntries) {
            return;
        }
        makeRoom(index + 1);
        array[index + 1] = array[index];
            
        // Alternative (faster, uses native code):
        // System.arraycopy(array, index, array, index + 1, numberOfEntries - index);
    }
    
    private void removeGap(int index){
        // System.arraycopy(array, index + 1, array, index, numberOfEntries - index - 1);
        // if numberOfEntries = 5, index = 3
        // 1. array[3] = array[4]
        // 2. array[4] = array[5]
        // 3. i = 4, numberOfEntries - 1 = 4, stop here
        /*
        Iterative implementation
        for (int i = index; i < numberOfEntries - 1; i++) {
            array[i] = array[i + 1];
        }
        */
        
        /*
        Recursive implementation 
        */
        if (index == numberOfEntries - 1) {
            return;
        }
        array[index] = array[index + 1];
        removeGap(index + 1);
        
        // manually release
        // array[numberOfEntries - 1] = null;
    }
    
    private boolean validateIndex(int index){
        return (index >= 0) && (index < numberOfEntries);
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

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 89 * hash + Arrays.deepHashCode(this.array);
        hash = 89 * hash + this.numberOfEntries;
        return hash;
    }
    
    @Override
    public ListInterface<T> deepCopy() {
        ArrayList<T> copyList = new ArrayList<>(this.numberOfEntries);
        for (int i = 0; i < this.numberOfEntries; i++) {
            T originalItem = this.array[i];
            try {
                T copiedItem = (T) originalItem.getClass()
                                    .getConstructor(originalItem.getClass())
                                    .newInstance(originalItem);
                copyList.add(copiedItem);
            } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException e) {
                copyList.add(originalItem);
            }
        }
        return copyList;
    }
    
    @Override
    public ListInterface<T> sortDesc() {
        ListInterface<T> sortedList = this.deepCopy();        
        // demonstrate buble sort (descending)
        // if [5, 3, 4, 6]
        // i = 0
        // 1. arr[0].compareTo(arr[1]) -> 5 - 3 = 2 < 0 -> false
        // 2. arr[1].compareTo(arr[2]) -> 3 - 4 = -1 < 0 -> true -> temp = arr[1], arr[1] = arr[2], arr[2] = temp, swapped = true
        // update -> [5, 4, 3, 6]
        // 3. arr[2].compareTo(arr[3]) -> 3 - 6 = -3 < 0 -> true -> temp = arr[2], arr[2] = arr[3], arr[3] = temp, swapped = true
        // update -> [5, 4, 6, 3]
        // !swapped -> false
        // i = 1, swapped = false
        // 4. arr[0].compareTo(arr[1]) -> 5 - 4 = 1 < 0 -> false
        // 5. arr[1].compareTo(arr[2]) -> 4 - 6 = -2 < 0 -> true -> temp = arr[1], arr[1] = arr[2], arr[2] = temp, swapped = true
        // update -> [5, 6, 4, 3]
        // !swapped -> false
        // i = 2, swapped = false
        // 6. arr[0].compareTo(arr[1]) -> 5 - 6 = -1 < 0 -> true -> temp = arr[0], arr[0] = arr[1], arr[1] = temp, swapped = true
        // update -> [6, 5, 4, 3]
        // !swapped -> false
        // i = 3 < numberOfEntries - 1 -> false, end for loop
        // return sortedList
        boolean swapped;
        for (int i = 0; i < numberOfEntries - 1; i++) {
            swapped = false; // everytimes reset flag
            for (int j = 0; j < numberOfEntries - 1 - i; j++) {
                if (sortedList.getEntry(j).compareTo(sortedList.getEntry(j + 1)) < 0) {
                    // swap
                    T temp = sortedList.getEntry(j);
                    sortedList.replace(j, sortedList.getEntry(j + 1));
                    sortedList.replace(j + 1, temp);
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
        return sortedList;
    }

    @Override
    public ListInterface<T> sortAsc() {
        ListInterface<T> sortedList = deepCopy();  
        // demonstrate buble sort (ascending)
        // if [5, 3, 4, 6]
        // i = 0
        // 1. arr[0].compareTo(arr[1]) -> 5 - 3 = 2 > 0 -> true -> temp = arr[0], arr[0] = arr[1], arr[1] = temp, swapped = true
        // update -> [3, 5, 4, 6]
        // 2. arr[1].compareTo(arr[2]) -> 5 - 4 = 1 > 0 -> true -> temp = arr[1], arr[1] = arr[2], arr[2] = temp, swapped = true
        // update -> [3, 4, 5, 6]
        // 3. arr[2].comapareTo(arr[3]) -> 5 - 6 = -1 > 0 -> false
        // !swapped -> false
        // i = 1, swapped = false
        // 4. arr[0].compareTo(arr[1]) -> 3 - 4 = -1 > 0 -> false
        // 5. arr[1].compareTo(arr[2]) -> 4 - 5 = -1 > 0 -> false
        // !swapped -> true, break loop, quit early
        // return sortedList
        boolean swapped;
        for (int i = 0; i < numberOfEntries - 1; i++) {
            swapped = false; // everytimes reset flag
            for (int j = 0; j < numberOfEntries - 1 - i; j++) {
                if (sortedList.getEntry(j).compareTo(sortedList.getEntry(j + 1)) > 0) {
                    // swap
                    T temp = sortedList.getEntry(j);
                    sortedList.replace(j, sortedList.getEntry(j + 1));
                    sortedList.replace(j + 1, temp);
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
        return sortedList;
    }

    @Override
    public ListInterface<T> reverse() {
        ListInterface<T> reversedList = deepCopy();
        for (int i = numberOfEntries - 1; i >= 0; i--) {
            reversedList.add(array[i]);
        }
        return reversedList;
    }

    @Override
    public T find(T object) {
        for (int i = 0; i < numberOfEntries; i++) {
            if (object.compareTo(array[i]) == 0) {
                return array[i];
            }
        }
        return null;
    }

    @Override
    public int indexOf(T object) {
        for (int i = 0; i < numberOfEntries; i++) {
            if (object.compareTo(array[i]) == 0) {
                return i;
            }
        }
        return -1;
    }

}
