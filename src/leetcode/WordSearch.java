/**
 * https://leetcode.com/problems/word-search/
 *
 * Output:
 * ------
 * true
 * true
 * false
 */

import java.util.*;

public class WordSearch {
    private boolean nbhChecks(char[][] board, String word, boolean[][] visited, int i, int j, int t) {
        visited[i][j] = true;

        if (t == word.length()-1) {
            visited[i][j] = false;
            return true;
        }

        int[][] directions = {{0,1}, {1,0}, {0,-1}, {-1,0}};

        for (int k = 0; k < directions.length; k++) {
            int m = i + directions[k][0];
            int n = j + directions[k][1];
            if (m < 0 || m >= board.length || n < 0 || n >= board[0].length) {
                continue;
            }
            if (!visited[m][n] && word.charAt(t+1) == board[m][n]) {
                if (nbhChecks(board, word, visited, m, n, t+1)) {
                    visited[i][j] = false;
                    return true;
                }
            }
        }
        visited[i][j] = false;
        return false;
    }

    private boolean calcExist(char[][] board, String word, boolean[][] visited) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (word.charAt(0) == board[i][j]) {
                    if (nbhChecks(board, word, visited, i, j, 0)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean exist(char[][] board, String word) {
        boolean[][] visited = new boolean[board.length][board[0].length];
        return calcExist(board, word, visited);
    }

    public static void main(String[] args) {
        char[][] board1 = {{'A','B','C','E'}, {'S','F','C','S'}, {'A','D','E','E'}};
        System.out.println(new WordSearch().exist(board1, "ABCCED"));
        char[][] board2 = {{'A','B','C','E'}, {'S','F','C','S'}, {'A','D','E','E'}};
        System.out.println(new WordSearch().exist(board2, "SEE"));
        char[][] board3 = {{'A','B','C','E'}, {'S','F','C','S'}, {'A','D','E','E'}};
        System.out.println(new WordSearch().exist(board3, "ABCB"));
    }
}

