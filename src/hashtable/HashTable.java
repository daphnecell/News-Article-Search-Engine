package hashtable;

import java.util.ArrayList;
import java.util.List;

public class HashTable <K,V> implements HashTableInterface<K, V> {
    private HashEntry<K,V>[] table;
    private int size;
    private int capacity;
    public long collisions;

    private int hashMethod;
    private int collisionMethod;
    private double loadFactorLimit;
    public static final int LP = 0;
    public static final int DH = 1;
    public static final int SSF = 0;
    public static final int PAF = 1;

    public HashTable(int initialCapacity, int hashMethod, int collisionMethod, double loadFactorLimit) {
        this.capacity = initialCapacity;
        this.hashMethod = hashMethod;
        this.collisionMethod = collisionMethod;
        this.loadFactorLimit = loadFactorLimit;
        this.size = 0;
        this.collisions = 0;
        this.table = new HashEntry[capacity];
    }



    public V add(K key, V value) {
        if ((key == null) || (value == null))
            throw new IllegalArgumentException("Cannot add null to a dictionary.");
        else{
            V oldValue;

            int index = getStartIndex(key);
            int finalIndex = findSlot(key, index);

            if (table[finalIndex] != null && table[finalIndex].getKey().equals(key)) {
                oldValue = table[finalIndex].getValue();
                table[finalIndex].setValue(value);
                return oldValue;
            }

            else {
                table[finalIndex] = new HashEntry<>(key, value);
                size++;
                if (isLoadFactorExceeded()){
                    resize();
                }
                return null;
            }
        }
    }

    private int getStartIndex(K key){
        if (hashMethod == SSF){
            return hashSSF((String)key);
        }
        else {
            return hashPAF((String)key);
        }
    }

    private int findSlot(K key, int startIndex) {
        int index = startIndex;
        int step = 0;

        while (table[index] != null) {

            if (table[index].getKey().equals(key)) {
                return index;
            }

            collisions++;

            step++;
            index = probe(startIndex, step, key);
        }

        return index;
    }

    public V getValue(K key) {
        int start = getStartIndex(key);
        int step = 0;
        int index = start;

        while (table[index] != null) {

            if (table[index].getKey().equals(key)) {
                return table[index].getValue();
            }

            step++;
            index = probe(start, step, key);
        }
        return null;
    }

    private int hashSSF(String key) {
        int sum = 0;
        key = key.toLowerCase();
        for (int i = 0; i < key.length(); i++) {
            sum += key.charAt(i);
        }
        return Math.floorMod(sum, capacity);
    }

    private int hashPAF(String key) {
        int result = 0;
        int z = 37;
        key = key.toLowerCase();
        for (int i = 0; i < key.length(); i++) {
            result =  (result*z + key.charAt(i) - 'a' + 1);
            result = Math.floorMod(result, capacity);
        }
        return result;
    }

    private int probe(int startIndex, int step, K key) {
        if (collisionMethod == LP) {
            return probeLP(startIndex, step);
        } else {
            return probeDH(startIndex, step, key);
        }
    }

    private int probeLP(int hash, int step) {
        return Math.floorMod(hash + step,capacity);
    }

    private int probeDH(int hash, int step, K key) {
        int x = (hash + step * secondHash((String)key)) % capacity;
        if (x < 0){
            x += capacity;
        }
        return x;
    }

    private int secondHash(String key) {
        key = key.toLowerCase();
        int sum = 0;
        int h2;
        for (int i = 0; i < key.length(); i++) {
            sum += key.charAt(i);
        }
        h2 = Math.floorMod(sum*7 + 1, capacity);
        if (h2 == 0) {
            h2 = 1;
        }
        return h2;
    }

    private void resize() {
        HashEntry<K,V>[] oldTable = table;
        int oldCapacity = capacity;
        capacity = PrimeUtils.nextPrime(oldCapacity * 2);
        this.table = new HashEntry[capacity];
        for (int i = 0; i < oldCapacity; i++) {
            if (oldTable[i] != null) {
                add(oldTable[i].getKey(), oldTable[i].getValue());
            }
        }
    }

    private boolean isLoadFactorExceeded() {
        return (double) size / capacity >= loadFactorLimit;
    }

    public List<K> getKeyList() {
        List<K> keyList = new ArrayList<>();

        for (int i = 0; i < capacity; i++) {
            if (table[i] != null) {
                keyList.add(table[i].getKey());
            }
        }

        return keyList;
    }

    @Override
    public int getSize() { return size; }

    @Override
    public int getCapacity() { return capacity; }

    @Override
    public long getCollisions() { return collisions; }

}
