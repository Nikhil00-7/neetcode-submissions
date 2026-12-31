class Solution {
    public boolean exist(char[][] board, String word) {

      int n = board.length;
      int m = board[0].length;

      boolean[][] visited = new boolean [n][m];

      for(int i =0; i< n; i++){
        for(int j = 0;j <m ; j++){

            if(!visited[i][j] && board[i][j] == word.charAt(0)){
                if(dfs(board , visited , word , 0 , i , j , n ,m)){
                    return true;
                }
            }
        }
      }  
      return false;
    }

    boolean isValid(int row , int col , int n ,int m){
        return row >= 0 && row  < n && col >= 0  && col < m;
    }

    int []x ={-1,1,0,0};
    int []y = {0,0,-1,1};

    boolean dfs(char [][]board , boolean [][]visited , String word , int  index  , int i ,int j , int n ,int m){
        visited[i][j] = true;

        if(index  == word.length()-1){
            return true;
        }

        for(int k = 0 ; k< 4; k++){
            int row = i + x[k];
            int col = j + y[k];
            if(isValid(row , col , n , m)  && !visited[row][col]  && board[row][col] == word.charAt(index +1)){
                if(dfs(board , visited , word , index +1 , row ,col , n , m)){
                    return true;
                }
            }
        }
        visited[i][j] = false;
        return false;
    }
}
