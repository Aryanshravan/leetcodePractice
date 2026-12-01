class Solution {

class Pair{
    int row;
    int col;
    Pair(int row,int col){
        this.row = row;
        this.col = col;
    }
}
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int count = 0;
        boolean[][] vis = new boolean[n][m];
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(vis[i][j] == false && grid[i][j] == '1'){
                    //bfs(i,j,vis,grid);
                    dfs(i,j,vis,grid);
                    count++;
                }
            }
        }
        return count;
    }
    public void dfs(int i ,int j ,boolean[][] vis, char[][] grid){
        int n = grid.length;
        int m = grid[0].length;
        vis[i][j] = true;
        if(i-1 >= 0 && grid[i-1][j]=='1' && vis[i-1][j] == false){
            dfs(i-1,j,vis,grid);
        }
         if(i+1 < n && grid[i+1][j]=='1' && vis[i+1][j] == false){
            dfs(i+1,j,vis,grid);
        }
         if(j-1 >=0 && grid[i][j-1]=='1' && vis[i][j-1] == false){
            dfs(i,j-1,vis,grid);
        }
         if(j+1<m && grid[i][j+1]=='1' && vis[i][j+1] == false){
            dfs(i,j+1,vis,grid);
        }

    }
    public void bfs(int i,int j, boolean[][] vis,char[][] grid){
        int n = grid.length;
        int m = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(i,j));
        vis[i][j] = true;
        while(!q.isEmpty()){
            Pair front = q.remove();
            int row = front.row;
            int col = front.col;
            //top row-1,col
            if(row > 0){
                if(grid[row-1][col] == '1' && vis[row-1][col] == false){
                    q.add(new Pair(row-1,col));
                    vis[row-1][col] = true;
                }
            }
            //bottom row+1,col
            if((row+1) < n){
                if(grid[row+1][col] == '1' && vis[row+1][col] == false){
                    q.add(new Pair(row+1,col));
                    vis[row+1][col] = true;
                }
            }
             //left row,col-1
            if(col >0){
                if(grid[row][col-1] == '1' && vis[row][col-1] == false){
                    q.add(new Pair(row,col-1));
                    vis[row][col-1] = true;
                }
            }
             //right row,col+1
            if(col+1 < m){
                if(grid[row][col+1] == '1' && vis[row][col+1] == false){
                    q.add(new Pair(row,col+1));
                    vis[row][col+1] = true;
                }
            }
        }
    }
}