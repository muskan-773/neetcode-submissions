class Solution {
    public boolean isValidSudoku(char[][] board) {

        //Row Verification
        for(int i = 0;i < 9;i++){
            Set<Character> st = new HashSet<>();
            for(int j = 0;j < 9;j++){
                if(board[i][j] == '.') continue;
                if(st.contains(board[i][j])) return false;

                st.add(board[i][j]);
            }
        }

        //Column Verification
        for(int j = 0;j < 9;j++){
            Set<Character> st = new HashSet<>();
            for(int i = 0;i < 9;i++){
                if(board[i][j] == '.') continue;
                if(st.contains(board[i][j])) return false;

                st.add(board[i][j]);
            }
        }

        //Box Verification
        for (int r = 0; r < 9; r += 3) {
            for (int c = 0; c < 9; c += 3) {

                HashSet<Character> st = new HashSet<>();

                for (int i = r; i < r + 3; i++) {
                    for (int j = c; j < c + 3; j++) {

                        char ch = board[i][j];

                        if (ch == '.') continue;

                        if (st.contains(ch)) return false;

                        st.add(ch);
                    }
                }
            }
        }
        return true;
    }
}
