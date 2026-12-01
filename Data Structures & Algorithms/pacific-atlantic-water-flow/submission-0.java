class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> result = new ArrayList<>();

         int n = heights.length;
         int m = heights[0].length;

         boolean [][]pacific = new boolean[n][m];
         boolean [][] atlantic = new boolean [n][m];

         for(int i =0; i < n;i++){
            dfs(i , 0 , pacific , heights,n,m);
         }

         for(int j = 0; j< m ; j++){
            dfs(0 , j , pacific , heights ,n ,m);
         }
         for(int  i =0; i< n ; i++){
            dfs(i ,m-1 , atlantic , heights , n ,m);
         }

         for(int  j =0; j< m ;j++){
            dfs(n-1 , j, atlantic , heights , n ,m);
         }

         for(int i =0; i< n ;i++){
            for(int j = 0; j< m ; j++){
                if(pacific[i][j]&& atlantic[i][j]){
                    result.add(Arrays.asList(i,j));
                }
            }
         }
        return result;
    }

    int [] x ={-1,1,0,0};
    int []y = {0,0,1,-1};
    
boolean isValid(int row ,int col ,int n , int m ){
    return row>=0 && row< n && col >= 0 && col <m;
}
    void dfs(int i , int j ,boolean[][] visited ,int [][]heights , int n ,int m){
        visited[i][j] = true;
        
        for(int k = 0; k< 4; k++){
            int row = i + x[k];
            int col = j + y[k];

            if(isValid(row , col , n , m)&&!visited[row][col]  && heights[row][col]>= heights[i][j]){
                dfs(row , col , visited  , heights,n,m);
            }
        }
    }
}
