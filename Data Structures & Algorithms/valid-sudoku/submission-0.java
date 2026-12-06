class Solution {
    public boolean isValidSudoku(char[][] board) {
        List<Set<Character>> rows = new ArrayList<>();
        List<Set<Character>> columns = new ArrayList<>();
        List<Set<Character>> boxes = new ArrayList<>();

        for(int i=0; i<9; i++){
            rows.add(new HashSet<>());
            columns.add(new HashSet<>());
            boxes.add(new HashSet<>());
        }
        
        for(int r=0; r<9; r++){
            for(int c=0; c<9; c++){
                char ch = board[r][c];
                if(ch=='.'){continue;}
                int box = (r/3)*3 + (c/3);
                if(rows.get(r).contains(ch) || columns.get(c).contains(ch) || boxes.get(box).contains(ch) ){
                    return false;
                }
                rows.get(r).add(ch);
                columns.get(c).add(ch);
                boxes.get(box).add(ch);
            }
        }
        return true;
    }
}
