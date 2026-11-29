class MyHashMap {

    private static final Integer BUCKET_SIZE = 100;
    class Entity{
        int key;
        int value;

        Entity(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private List<List<Entity>> buckets;

    public MyHashMap() {
        buckets = new ArrayList<>(BUCKET_SIZE);
        for (int i = 0; i < BUCKET_SIZE; i++) {
            buckets.add(new LinkedList<>());
        }
    }
    
    public void put(int key, int value) {
        int hash = getHash(key);
        List<Entity> elements = buckets.get(hash);
        for (Entity entity : elements) {
            if (entity.key == key) {
                entity.value = value;
                return;
            }
        }
        elements.add(new Entity(key, value));
    }
    
    public int get(int key) {
        int hash = getHash(key);
        List<Entity> elements = buckets.get(hash);
        for (Entity entity : elements) {
            if (entity.key == key) {
                return entity.value;
            }
        }
        return -1;
    }
    
    public void remove(int key) {
        int hash = getHash(key);
        List<Entity> elements = buckets.get(hash);
        Entity ent = null;
        for (Entity entity : elements) {
            if (entity.key == key) {
                ent = entity;
            }
        }
        if (ent != null) {
            elements.remove(ent);
        }
        
    }

    private int getHash(int key) {
        return key % BUCKET_SIZE;
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */