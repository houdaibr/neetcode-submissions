class Solution {
    public int evalRPN(String[] tokens) {

        Deque<Integer> dq= new ArrayDeque<>();
        for(String s: tokens){

            if(Character.isDigit(s.charAt(0)) || s.length() > 1){
                int num= Integer.parseInt(s);
                dq.push(num);
            }else if(s.equals("+")){
                int val=dq.pop();
                int val2=dq.pop();
                dq.push(val+val2);

            } else if(s.equals("*")){
                int val=dq.pop();
                int val2=dq.pop();
                dq.push(val*val2);

            }
        else if(s.equals("-")){
                int val=dq.pop();
                int val2=dq.pop();
                dq.push(val2-val);

            }else if(s.equals("/")){
                int val=dq.pop();
                int val2=dq.pop();
                dq.push((int)val2/val);

            }
        }
        return dq.pop();

        
    }
}
