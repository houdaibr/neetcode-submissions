class PrefixTree {
        PrefixTree [] children;
        boolean isEndOfWord;

    public PrefixTree() {
         children=new PrefixTree[26];
         isEndOfWord=false;
    }

    public void insert(String word) {
         PrefixTree current=this;
        for(char c:word.toCharArray()){
          int index=c-'a';
         if(current.children[index]==null){
            current.children[index]= new PrefixTree();
         }
           current= current.children[index];
        }
        current.isEndOfWord=true;

    }

    public boolean search(String word) {
        PrefixTree cur=this;
        for(char c:word.toCharArray()){
            if(cur.children[c-'a']==null){
                return false;
            }
            cur=cur.children[c-'a'];
        }
        return cur.isEndOfWord;

    }

    public boolean startsWith(String prefix) {
         PrefixTree cur=this;
        for(char c:prefix.toCharArray()){
            if(cur.children[c-'a']==null){
                return false;
            }
            cur=cur.children[c-'a'];
        }
        return true;

    }
}
