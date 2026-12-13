class LRUCache {

    static class Node{
        int val;
        int key;
        Node next;
        Node prev;
        
        Node(){
            this.prev=null;
            this.next=null;
        }
         Node(int key, int val){
            this.key=key;
            this.val=val;
            this.next=null;
            this.prev=null;
                    }
    }
    
   Map<Integer,Node> map;
   Node head;
   Node tail;
   int capacity;
    public LRUCache(int capacity) {
        map= new HashMap<>();
        this.capacity=capacity;
          head= new Node();
        tail= new Node();
        head.next=tail;
        tail.prev=head;
        
    }
    
    public int get(int key) {
        Node node= map.get(key);
        if(node ==null){
            return -1;
        } 
        
        if(node!=head.next){
        Node prev=node.prev;
        Node next=node.next;
       prev.next=next;
       next.prev=prev;

        Node oldHead = head.next;
      node.prev=head;
        node.next=oldHead;
        oldHead.prev=node;
          head.next=node;

        }
        return node.val;
    }
    
    public void put(int key, int value) {
               

        if(map.containsKey(key)){
                 Node node=map.get(key);


                node.val=value;

         
            if(head.next!=node){
 Node prev= node.prev;
            Node next=node.next;
            prev.next=next;
            next.prev=prev;
            Node oldHead=head.next;
            node.prev=head;
            node.next=oldHead;
            oldHead.prev=node;
            head.next=node;
}
            
        }else{
            if(map.size()>=capacity){
               
            Node removed=tail.prev;
            Node prev=removed.prev;
            Node next=removed.next;
            prev.next=next;
            next.prev=prev;
            
            map.remove(removed.key);
           
            }
            Node newNode = new Node(key,value);
            Node oldHead=head.next;
            newNode.next=oldHead;
            newNode.prev=head;
            head.next=newNode;
            oldHead.prev=newNode;
               map.put(key, newNode);

        }
    }
}
