/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package adt;

/**
 *
 * @author ng jun yong
 * @param <T>
 */
public interface ListInterface<T> {
    public boolean add(T newEntry);
    public boolean insert(int index, T newEntry);
    public T remove(int index);
    public void clear();
    public boolean replace(int index, T newEntry);
    public T getEntry(int index);
    public boolean contains(T anEntry);
    public int getNumberOfEntries();
    public boolean isEmpty();
    public boolean isFull();
    public ListInterface<T> deepCopy();
    public ListInterface<T> sortAsc();
    public ListInterface<T> sortDesc();
    public ListInterface<T> reverse();
    public T find(T object);
    public int indexOf(T object);
}
