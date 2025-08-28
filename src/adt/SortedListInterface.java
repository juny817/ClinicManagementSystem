/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package adt;

import org.w3c.dom.Node;

/**
 *
 * @author yys87
 * @param <T>
 */
public interface SortedListInterface<T extends Comparable<T>> {
    public boolean add(T newEntry);
    public boolean remove(T anEntry);
    public boolean contains(T anEntry);
    public void clear();
    public int getNumberOfEntries();
    public boolean isEmpty();
    public T retrive(T anEntry);
    public T getData(int position);
    public boolean remove(int anEntryIndex);
    public boolean replace(int anEntryIndex, T entry);
    //add new operation here
}
