class Solution {
    public int[] findOrder(int n, int[][] prer) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        int m = prer.length;
        for(int i=0;i<m;i++){
            adj.get(prer[i][1]).add(prer[i][0]);
        }
        int indegree[] = new int[n];
        for(int i=0;i<n;i++){
            for(int it:adj.get(i)){
                indegree[it]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<n;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        int[] topo  = new int[n];
        int ind=0;
        while(!q.isEmpty()){
            int node = q.peek();
            q.remove();
            topo[ind++]=node;
            for(int it:adj.get(node)){
                indegree[it]--;
                if(indegree[it]==0) q.add(it);
            }
        }
        if(ind==n) return topo;
        int[] arr = {};
        return arr;
        
    }
}