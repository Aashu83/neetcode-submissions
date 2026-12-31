class Solution {
    private void bfs(int row,int col,boolean[][]vis,char[][]board)
    {
        int m = board.length;
        int n = board[0].length;
        vis[row][col] = true;
        int[] dx = new int[]{0,0,1,-1};
        int[] dy = new int[]{1,-1,0,0};
        Queue<int[]>q = new LinkedList<>();
        q.offer(new int[]{row,col});
        while(!q.isEmpty())
        {
            int[] arr = q.poll();
            int x = arr[0];
            int y = arr[1];
            for(int k=0;k<4;k++)
            {
                int nx = x + dx[k];
                int ny = y + dy[k];
                if(nx>=0 && nx<m && ny>=0 && ny<n && board[nx][ny] == 'O' && !vis[nx][ny])
                {
                    vis[nx][ny] = true;
                    q.offer(new int[]{nx,ny});
                }
            }
        }
    }
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        boolean[][]vis = new boolean[m][n];
        //bfs has to make the unvisited Os on boundary as visited and for the Os adjacent to the same, make them visited 
        for(int i=0;i<m;i++)
        {
            if(board[i][0] == 'O' && !vis[i][0]) bfs(i,0,vis,board);
            if(board[i][n-1] == 'O' && !vis[i][n-1]) bfs(i,n-1,vis,board);
        }
        for(int j=0;j<n;j++)
        {
            if(board[0][j] == 'O' && !vis[0][j]) bfs(0,j,vis,board);
            if(board[m-1][j] == 'O' && !vis[m-1][j]) bfs(m-1,j,vis,board);
        }
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(board[i][j] == 'O' && !vis[i][j]) board[i][j] = 'X';
            }
        }
    }
}
