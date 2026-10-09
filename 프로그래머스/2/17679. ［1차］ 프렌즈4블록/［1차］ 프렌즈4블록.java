import java.util.*;

class Solution {
    
    static int[] dy = {1,1,0};
    static int[] dx = {0,1,1};
    static int[][] used;     // 사용 표기 배열
    static char[][] grid;    // NxN 판 
    
    public int solution(int m, int n, String[] board) {
        /* 초기화 */
        init(m, n, board);
        
        /* 탐색 */
        int answer = search(m, n);
        
        /* 정답 */
        return answer;
    }
    
    static int search(int m, int n) {
        int result = 0;
        while(true) {
            int count = getCount(m, n); // 블록 조회
            if( count == 0 ) break;
            result += count;
            removeBoard(m, n);          // 블록 제거
        }
        return result;
    }
    
    static void removeBoard(int m, int n) {
        // 사용한 영역 n(null) 표기
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(used[i][j]>0){
                    grid[i][j] = 'n';
                }
            }
        }

        // 아래로 밀착
        for(int i=0; i<n; i++) {
            for(int j=m-2; j>=0; j--) {
                if(grid[j][i]=='n') continue;
                int curY = j;
                int nextY = j+1;
                while(true) {
                    if(nextY > m-1) break;
                    if(grid[nextY][i]!='n') break;
                    char curChar = grid[curY][i];
                    grid[nextY][i] = curChar; 
                    grid[curY][i] = 'n'; // 현재칸 <-> 아래칸 스왑처리
                    curY++;
                    nextY++;
                }
            }
        }
        // uesd 배열 초기화
        for(int i=0; i<m; i++) {
            Arrays.fill(used[i], 0);
        }
    }
    
    static int getCount(int m, int n) {
        int result = 0;
        for(int i=0; i<m-1; i++){
            for(int j=0; j<n-1; j++){
                char curChar = grid[i][j];
                if(curChar =='n') continue;
                if( curChar == grid[i+dy[0]][j+dx[0]] 
                   && curChar == grid[i+dy[1]][j+dx[1]]
                   && curChar == grid[i+dy[2]][j+dx[2]]) {
                    if(used[i][j] == 0) result++;
                    if(used[i+dy[0]][j+dx[0]] == 0) result++;
                    if(used[i+dy[1]][j+dx[1]] == 0) result++;
                    if(used[i+dy[2]][j+dx[2]] == 0) result++;
                    used[i][j]++;
                    used[i+dy[0]][j+dx[0]]++;
                    used[i+dy[1]][j+dx[1]]++;
                    used[i+dy[2]][j+dx[2]]++;
                }
            }
        }
        return result;
    }
    
    static void init(int m, int n, String[] board) {
        used = new int[m][n];
        grid = new char[m][n];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                grid[i][j] = board[i].charAt(j);
            }
        }       
    }
}