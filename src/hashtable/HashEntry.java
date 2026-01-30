package hashtable;

public class HashEntry<K,V> {
    private K key;
    private V value;
    private boolean deleted;

    public HashEntry(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {return key;}
    public V getValue() {return value;}
    public boolean isDeleted(){return deleted;}

    public void setValue(V value){this.value = value;}
    public void setDeleted(boolean deleted){this.deleted = deleted;}

}
