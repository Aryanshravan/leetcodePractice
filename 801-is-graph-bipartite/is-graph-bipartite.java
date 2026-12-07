class Solution {
    public boolean isBipartite(int[][] adj) {
        int n = adj.length;
        int[] vis = new int[n];
        Arrays.fill(vis,-1);
        for(int i = 0;i<n;i++){
            if(vis[i] == -1){
                if(!bfs(i,adj,vis)){
                   return false;
                }
            }
        }
        return true;
    }
    public boolean bfs(int i,int[][] adj,int[] vis){
        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        vis[i] = 0;
        while(!q.isEmpty()){
            int front = q.remove();
            for(int ele : adj[front]){
                if(vis[ele] == -1){
                    vis[ele] = 1-vis[front];
                    q.add(ele);
                }
                if(vis[ele] == vis[front]){
                    return false;
                }
            }
        }
        return true;
    }
}