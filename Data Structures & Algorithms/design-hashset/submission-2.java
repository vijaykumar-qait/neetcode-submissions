class MyHashSet {

    private static int N = 10000;
    private LinkedList<Integer> [] buckets;

    public MyHashSet() {
        buckets = new LinkedList[N];
        for ( int i=0; i<N; i++ ) {
            buckets[i] = new LinkedList<>();
        }
    }
    
    public void add(int key) {
        if ( !contains(key))  {
            buckets[hash(key)].add(key);
        }
    }
    
    public void remove(int key) {
            buckets[hash(key)].remove(Integer.valueOf(key));
    }
    
    public boolean contains(int key) {
        if ( buckets[hash(key)].size() > 0 ) {
            LinkedList<Integer> bucket = buckets[hash(key)];
            for ( int val : bucket ) {
                if ( val == key ) {
                    return true;
                }
            }
        }
        return false;
    }

    private int hash(int key) {
    return key % N;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */