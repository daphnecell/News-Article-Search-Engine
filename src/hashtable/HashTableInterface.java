package hashtable;

import java.util.List;

public interface HashTableInterface<K, V> {

    /**
     * adds a new value to the hashtable and returns the old value if exists
     * */
    V add(K key, V value);


    /**
     * returns the value at the given key
     * */
    V getValue(K key);

    /**
     * returns a list of all keys
     * */
    List<K> getKeyList();

    /**
     * returns the size of the hashtable
     * */
    int getSize();

    /**
     * returns the capacity of the hashtable
     * */
    int getCapacity();

    /**
     * returns the number of collisions in the hashtable
     * */
    long getCollisions();

}

