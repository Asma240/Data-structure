class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<Character>[] rows = new HashSet[9];
        HashSet<Character>[] cols = new HashSet[9];
        HashSet<Character>[] box = new HashSet[9];
        
        for(int i=0;i<9;i++){
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            box[i] = new HashSet<>();

        }
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                char c = board[i][j];
                if(c=='.'){
                    continue;
                }
                if(rows[i].contains(c)){
                    return false;
                }
                    rows[i].add(c);
                
                if(cols[j].contains(c)){
                    return false;
                }
                    cols[j].add(c);
                
                int boxIndex = (i/3)*3+(j/3);
                if(box[boxIndex].contains(c)){
                    return false;
                }
                    box[boxIndex].add(c);

                
            }
    }
    return true;
    }
}