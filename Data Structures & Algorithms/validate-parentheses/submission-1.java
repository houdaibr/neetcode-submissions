class Solution {
    public boolean isValid(String s) {

        Deque<Character> q= new ArrayDeque<>();
        for(char c :s.toCharArray()){
            if(c=='(' || c=='{'|| c=='['){
                q.push(c);
            } else if(q.isEmpty()){
                return false;
            }
            else if(c==')'){
                if(q.poll()!='('){
                    return false;
                }

            }else if(c=='}'){
                 if(q.poll()!='{'){
                    return false;
                }
            }else if(c==']'){
                 if(q.poll()!='['){
                    return false;
                }
            }
            else{
                q.push(c);
            }
        }
        return q.isEmpty();
        
    }
}
