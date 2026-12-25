class WordDictionary {
    WordDictionary [] children;
     boolean isEndOfWord;


    public WordDictionary() {
        children= new WordDictionary [26];
        isEndOfWord=false;
       
    }

    public void addWord(String word) {
        WordDictionary cur=this;
        


        for(char c :word.toCharArray()){
            int index= c-'a';
            if(cur.children[index]==null){
                cur.children[index]=new WordDictionary();
            }
            cur=cur.children[index];
        }
        cur.isEndOfWord=true;

    }
    public boolean dfs(String word,int index, WordDictionary cur){
        if(index==word.length()){
            return cur.isEndOfWord;
        }
        char c= word.charAt(index);
           if(c=='.'){
                for(WordDictionary child:cur.children){
                    if(child!=null && dfs(word,index+1,child)){
                        return true;
                        
                    }
                }
                return false;

            }
            int i=c-'a';
            if(cur.children[i]==null){
                return false;
            }
            return dfs(word,index+1,cur.children[i]);
        

    }

    public boolean search(String word) {
        return dfs(word,0,this);
               
}
}
