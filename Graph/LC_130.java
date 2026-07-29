package Graph;
class LC_130 {
    public void solve(char[][] board) {
        int n=board.length;
        int m =board[0].length;

        //Step1 : Traverse left and right
        for(int i=0;i<n;i++){
            if(board[i][0]=='O')
               dfs(board,i,0,n,m);
            if(board[i][m-1]=='O')
               dfs(board,i,m-1,n,m);
        }

        //Step2 : Traverse top and bottom
        for(int j=0;j<m;j++){
            if(board[0][j]=='O')
               dfs(board,0,j,n,m);
            if(board[n-1][j]=='O')
               dfs(board,n-1,j,n,m);
        }

        convert(board,n,m);
        
    }

    public void dfs(char[][] board, int i, int j, int n, int m){
        if(!isValid(board,i,j,n,m))
            return;
        
        board[i][j]='B';
        dfs(board,i+1,j,n,m);
        dfs(board,i-1,j,n,m);
        dfs(board,i,j+1,n,m);
        dfs(board,i,j-1,n,m);
    }
    
    public boolean isValid(char[][] board, int i, int j, int n, int m)
    {
        return (i>=0 && i<n && j>=0 && j<m && board[i][j]=='O');
    }

    public void convert(char[][] board, int n, int m)
    {
        for(int i=0; i<n;i++){
            for(int j=0;j<m;j++){
                if(board[i][j]=='B')
                   board[i][j]='O';  //restore
                else if(board[i][j]=='O')
                   board[i][j]='X';  
            }
        }
    }
}