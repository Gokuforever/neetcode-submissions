class MyHashSet {

    private List<Integer> buckets;

    public MyHashSet() {
        buckets = new ArrayList();
    }
    
    public void add(int key) {
        if (!buckets.contains(key)) {
            buckets.add(Integer.valueOf(key));
        }
    }
    
    public void remove(int key) {
        if (this.contains(key)) {
            buckets.remove(Integer.valueOf(key));
        }
    }
    
    public boolean contains(int key) {
        return buckets.contains(key);
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */