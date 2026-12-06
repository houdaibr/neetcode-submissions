class TimeMap {
    Map<String, TreeMap<Integer, String>> map;
    public TimeMap() {
    map = new HashMap<>();
        
    }
    
    public void set(String key, String value, int timestamp) {
        if(!map.containsKey(key)){
        TreeMap<Integer,String> val= new TreeMap<>();
        val.put(timestamp,value);
        map.put(key,val);
        }else{
            TreeMap<Integer,String> m= map.get(key);
            m.put(timestamp,value);
        }
    }
    
    public String get(String key, int timestamp) {
        TreeMap<Integer,String> m=map.get(key); 
        if(m==null){
            return "";
        }
Integer ts = m.floorKey(timestamp);
  if (ts == null) {
    return "";
}
return m.get(ts);

    }
}
