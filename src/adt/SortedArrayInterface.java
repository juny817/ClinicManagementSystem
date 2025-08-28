
package adt;

/**
 *
 * @author lim yong zhe
 */


public interface SortedArrayInterface<T extends Comparable<T>> {
    
    public boolean add(T newEntry);
 
    public T remove(int givenPosition);
 
    public T getEntry(int givenPosition);

    public int getNumberOfEntries();

    public boolean isEmpty();

    public void clear();
}

