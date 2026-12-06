class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n= isConnected.length;
        boolean vis[] = new boolean[n];
        int count=0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs(vis,isConnected,i);
                count++;
            }

        }
        return count;
        
    }
    public static void dfs(boolean[] vis,int[][] isConnected,int node){
        vis[node] = true;
        for(int i=0;i<isConnected.length;i++){
            if(isConnected[node][i]==1 && !vis[i]){
                dfs(vis,isConnected,i);
            }
        }
    }
}