/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adt;

/**
 *
 * @author lim yong zhe
 */

public class SortedArrayList<T extends Comparable<T>> implements SortedArrayInterface<T> {
    
    private T[] list;
    private int numberOfEntries;
    private static final int DEFAULT_CAPACITY = 50;

    @SuppressWarnings("unchecked")
    public SortedArrayList() {
        list = (T[]) new Comparable[DEFAULT_CAPACITY];
        numberOfEntries = 0;
    }

    @Override
    public boolean add(T newEntry) {
        int i = 0;
        while (i < numberOfEntries && newEntry.compareTo(list[i]) > 0) {
            i++;
        }

        for (int j = numberOfEntries; j > i; j--) {
            list[j] = list[j - 1];
        }

        list[i] = newEntry;
        numberOfEntries++;
        return true;
    }

    @Override
    public T remove(int givenPosition) {
        if (givenPosition >= 0 && givenPosition < numberOfEntries) {
            T result = list[givenPosition];
            for (int i = givenPosition; i < numberOfEntries - 1; i++) {
                list[i] = list[i + 1];
            }
            numberOfEntries--;
            return result;
        }
        return null;
    }

    @Override
    public T getEntry(int givenPosition) {
        if (givenPosition >= 0 && givenPosition < numberOfEntries) {
            return list[givenPosition];
        }
        return null;
    }

    @Override
    public int getNumberOfEntries() {
        return numberOfEntries;
    }

    @Override
    public boolean isEmpty() {
        return numberOfEntries == 0;
    }

    @Override
    public void clear() {
        numberOfEntries = 0;
    }
}
