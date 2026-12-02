class MinStack {
Deque<Integer> s;
        Deque<Integer> min;
    public MinStack() {
        s= new ArrayDeque<>();
        min= new ArrayDeque<>();
        
        
    }
    
    public void push(int val) {
        s.push(val);
        if(min.isEmpty()){
            min.push(val);
        }else{
            if(min.peek()>=val){
         min.push(val);
            }
        }
        
    }
    
    public void pop() {
       int deleted= s.pop();
        if(!min.isEmpty() && min.peek()==deleted){
          min.pop();
        }

        
    }
    
    public int top() {
        return s.peek();
        
    }
    
    public int getMin() {
        return min.peek();
        
    }
}
