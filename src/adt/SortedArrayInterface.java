
package adt;

/**
 *
 * @author LIM11
 */


public interface SortedArrayInterface<T extends Comparable<T>> {
    
    // Insert item while keeping list sorted
    public boolean add(T newEntry);

    // Remove entry at a given position (optional)
    public T remove(int givenPosition);

    // Get entry at position
    public T getEntry(int givenPosition);

    // Number of entries
    public int getNumberOfEntries();

    // Check if empty
    public boolean isEmpty();

    // Clear all entries
    public void clear();
}

