class MyHashSet {
    boolean[] bucket;
   
   public MyHashSet(){
        bucket=new boolean[1000001];
   }

   public void add(int key){
        bucket[key]=true;
   }

   public boolean contains(int key){
        return bucket[key];
   }

   public void remove(int key){
        bucket[key]=false;
   }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */
/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */