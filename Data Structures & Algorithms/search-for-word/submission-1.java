class Solution {
    public boolean dfs(char [][] board, String word, int i , int j , int index){
                int dir [] []={{-1,0},{1,0},{0,-1},{0,1}};

       
        if(i<0 || j<0 || i>=board.length || j>=board[0].length || board[i][j]!=word.charAt(index)){
            return false;
        }
         if(index==word.length()-1){
            return true;
        }
        char temp= board[i][j];
        board[i][j]='*';
        for(int [] d:dir){
            int di=i+d[0];
            int dj=j+d[1];
            if(dfs(board,word,di,dj,index+1)){
                board[i][j]=temp;
                return true;
            }
            
        }
        board[i][j]=temp;
            return false;
    }

    public boolean exist(char[][] board, String word) {
        int dir [] []={{-1,0},{1,0},{0,-1},{0,1}};
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if (dfs(board,word,i,j,0)){
                    return true;
                }
            }
        }
        return false;
    }
}
