class Solution {
    public boolean checkInclusion(String s1, String s2) {
        Map<Character,Integer> m1= new HashMap<>();
      Map<Character,Integer> m2= new HashMap<>();
      if(s1.length()>s2.length()){
        return false;

      }
      for(char c: s1.toCharArray()){
        m1.put(c,m1.getOrDefault(c,0)+1);
      }
      int left=0;
      for(int right=0;right<s2.length();right++){
              char key=s2.charAt(right);
                m2.put(key,m2.getOrDefault(key,0)+1);

                
                if(right-left+1>s1.length()){
              char keyLeft=s2.charAt(left);

                    if(m2.get(keyLeft)<=1){
m2.remove(keyLeft);
         } else{                      
                                     m2.put(keyLeft,m2.get(keyLeft)-1);

               }
                                  left++;
    
                    }
                 if(right-left+1==s1.length()){
             if(m2.equals(m1)){
                return true;

             }
                }
                }
                

      
     


    
  
    
    return false;
}
}