class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character,Integer> map= new HashMap<>();
        int left=0;
        int max=0;
        for(int right=0;right<s.length();right++){
            char key=s.charAt(right);
            map.put(key,map.getOrDefault(key,0)+1);
            int maxFreq=Collections.max(map.values());
                        int replac=right-left+1-maxFreq;
                        if(replac>k){
                            char leftChar=s.charAt(left);
                            map.put(leftChar,map.getOrDefault(leftChar,0)-1);
                            if(map.get(leftChar)<=1){
                               map.remove(leftChar);
                            }
                            left++;

                        }
                        max=Math.max(right-left+1,max);

        }
        return max;
    }
}
