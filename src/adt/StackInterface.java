/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package adt;

/**
 *
 * @author choon
 * @param <T>
 */
public interface StackInterface<T> {
     public void push(T newEntry);
     public T pop();
     public T peek();
     public boolean isEmpty();
     public void clear();
     public T[] toArray(T[] array);
     public int getArrayLength();
     public boolean isFull();
     public int getSize();
}
