/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adt;

/**
 *
 * @author choon
 * @param <T>
 */
public class ArrayStack<T> implements StackInterface<T> {

  private T[] array;
  private int topIndex; // index of top entry
  private static final int DEFAULT_CAPACITY = 50;

  public ArrayStack() {
    this(DEFAULT_CAPACITY);
  }

  public ArrayStack(int initialCapacity) {
    array = (T[]) new Object[initialCapacity];
    topIndex = -1;
  }

  @Override
  public void push(T newEntry) {
    if (topIndex < array.length - 1) {
      topIndex++;
      array[topIndex] = newEntry;
    }
  }



  @Override
  public T pop() {
    T top = null;
    
    if (!isEmpty()) {
      top = array[topIndex];
      array[topIndex] = null;
      topIndex--;
    } // end if
    
    return top;
  } 

  @Override
  public boolean isEmpty() {
    return topIndex < 0;
  } 

  @Override
  public void clear() {
    topIndex = -1;
  }
  
  @Override
  public T peek(){
    if (isEmpty()) {
        return null;
    }
    else {
        return array[topIndex]; // Return the top element
    }
  }
  
  @Override
  public int getArrayLength(){
      return array.length;
  }
  
  // Add method to get current stack size
  public int getSize() {
      return topIndex + 1;
  }
  
  // Add method to check if stack is full
  public boolean isFull() {
      return topIndex == array.length - 1;
  }
  
  // Add method to get all elements as array
  public T[] toArray(T[] array) {
      if (isEmpty()) {
          return array;
      }
      
      int size = getSize();
      if (array.length < size) {
          array = (T[]) new Object[size];
      }
      
      for (int i = 0; i < size; i++) {
          array[i] = this.array[i];
      }
      
      return array;
  }

}