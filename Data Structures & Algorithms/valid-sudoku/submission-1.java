class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0;i<board.length;i++){
            HashSet set = new HashSet<>();
            for(int j=0;j<board.length;j++){
                if(set.contains(board[i][j])){
                    return false;
                }
                else{
                    if(Character.isDigit(board[i][j])){
                        set.add(board[i][j]);
                    }
                }
            }
        }
        for(int i=0;i<board.length;i++){
            HashSet set = new HashSet<>();
            for(int j=0;j<board.length;j++){
                if(set.contains(board[j][i])){
                    return false;
                }
                else{
                    if(Character.isDigit(board[j][i])){
                        set.add(board[j][i]);
                    }
                }
            }
        }
        
            HashSet set1 = new HashSet<>();
            HashSet set2 = new HashSet<>();
            HashSet set3 = new HashSet<>();
            
        for(int i=0;i<board.length;i++){
            if(i%3==0){
            set1.clear();
            set2.clear();
            set3.clear(); 
            }
            for(int j=0;j<board.length;j++){
                int eq= (((i/3)*3+(j/3))%3);
                if(eq==0){
                if(set1.contains(board[i][j])){
                    return false;
                }
                else{
                    if(Character.isDigit(board[i][j])){
                        set1.add(board[i][j]);
                    }
                }
                }
                if(eq==1){
                if(set2.contains(board[i][j])){
                    return false;
                }
                else{
                    if(Character.isDigit(board[i][j])){
                        set2.add(board[i][j]);
                    }
                }
                }
                if(eq==2){
                if(set3.contains(board[i][j])){
                    return false;
                }
                else{
                    if(Character.isDigit(board[i][j])){
                        set3.add(board[i][j]);
                    }
                }
                }
        }
        
        }
        //System.out.println(n);
        return true;
    }
}
