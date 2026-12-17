class Solution {
    public boolean exist(char[][] board, String word) {
    for(int i=0;i<board.length;i++){
        for(int j=0;j<board[0].length;j++){
            if(search(0,board,word,i,j)){
                return true;
            }
        }
    }
    return false;
    }
    boolean search(int index, char[][] board, String word,int row,int col){
        if(index== word.length()){
            return true;
        }
        if(row<0|| col<0||row>=board.length || col>=board[0].length){
            return false;
        }
        if(board[row][col]!=word.charAt(index)){
            return false;
        }
        char temp = board[row][col];
        board[row][col]='#';
        boolean found=
        search(index+1,board,word,row-1,col)|| 
        search(index+1,board,word,row+1,col)||
        search(index+1,board,word,row,col-1)||
        search(index+1,board,word,row,col+1);
    board[row][col]=temp;
    return found;
    }
}