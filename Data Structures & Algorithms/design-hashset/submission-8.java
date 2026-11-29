class MyHashSet {

    private static Integer SIZE = 100;
    private List<List<Integer>> buckets;

    public MyHashSet() {
        buckets = new ArrayList<>(SIZE);
        for (int i = 0; i < SIZE; i++) {
            buckets.add(null);
        }
    }
    
    public void add(int key) {
        int hash = getHash(key);
        List<Integer> element = buckets.get(hash);
        if (element == null) {
            List<Integer> list = new LinkedList<>();
            list.add(key);
            buckets.set(hash, list);
        } else {
            if (!element.contains(key)) {
                element.add(key);
            }
        }
    }
    
    public void remove(int key) {
        if (this.contains(key)) {
            buckets.get(getHash(key)).remove(Integer.valueOf(key));
        }
    }
    
    public boolean contains(int key) {
        int hash = getHash(key);
        List<Integer> element = buckets.get(hash);
        if (element == null) {
            return false;
        }
        return element.contains(Integer.valueOf(key));
    }

    private int getHash(int key) {
        return key % SIZE;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */