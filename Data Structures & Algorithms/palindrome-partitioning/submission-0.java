class Solution {

        List<List<String>> res = new ArrayList<>();
        public boolean isPalindrome(String s){
            int l=0;
            int r=s.length()-1;
            while(l<r){
                if(s.charAt(l)!=s.charAt(r)){
                    return false;
                }
                l++;
                r--;
            }
            return true;
        }
        public void backtrack(String s, int start,List<String> cur){
                if(start==s.length()){
                    res.add(new ArrayList(cur));
                    return;
                }
            for(int i=start;i<s.length();i++){
                String sub= s.substring(start,i+1);
                if(isPalindrome(sub)){
                    cur.add(sub);
                 backtrack(s,i+1,cur);
                    cur.remove(cur.size()-1);
                }
            }
        
        
         }
      public List<List<String>> partition(String s) {
               backtrack(s,0,new ArrayList<>());
               return res;
        }
   
}
