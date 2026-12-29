class Solution {
    public int findCircleNum(int[][] isConnected) {

     int n = isConnected.length;

     boolean []visited = new boolean [n];
      int count = 0;
     for(int city  =0; city< n; city++){
        if(!visited[city]){
            dfs(isConnected , city , visited );
            count++;
        }
     }
       return count;
    }

 void dfs(int [][]isConnected ,int city , boolean [] visited){
    visited[city] = true;

    for(int i = 0; i< isConnected.length; i++){
        if(isConnected[city][i] == 1 && !visited[i]){
            dfs(isConnected , i , visited);
        }
    }
 }
}