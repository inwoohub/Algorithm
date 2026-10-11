import java.io.*;
import java.util.*;

public class Main {

    static int N, M, result;
    static int[][] map;
    static int[] dy = {-1, 1, 0, 0}; // 상, 하, 좌, 우
    static int[] dx = {0, 0, -1, 1};
    static final int ARROW_DIRECTION = 4;

    public static void main(String[] args) throws IOException {
        /** 초기화 **/
        init();

        /** 탐색 **/
        search();

        /** 정답 출력 **/
        System.out.println(result);
    }

    static void search() {
        // 1. CCTV 좌표를 담은 리스트 만들기
        ArrayList<CCTV> list = new ArrayList<>(); // CCTV 리스트
        makeList(list);
        int[][] visited = new int[N][M]; // 방문 표기 배열 0은 미방문, CCTV별로 비트마스킹으로 표기

        // 2. 하나씩 꺼내보면서 모든 경우 탐색
        dfs(0, list, visited);
    }

    static void dfs(int idx, ArrayList<CCTV> list, int[][] visited) {
        // 종료 조건 (CCTV 전부 사용한 경우)
        if(idx == list.size()) {
            result = Math.min (result, getCount(visited));
            return;
        }
        CCTV cur = list.get(idx);
        if( cur.number == 1 ) {
            for(int i=0 ;i<ARROW_DIRECTION; i++){
                addCheck(cur.y, cur.x, i, idx, visited);
                dfs(idx+1, list, visited);
                removeCheck(cur.y, cur.x, i, idx, visited);
            }
        } else if( cur.number == 2) {
            for(int i=0; i<ARROW_DIRECTION; i=i+2) {
                addCheck(cur.y, cur.x, i, idx, visited);
                addCheck(cur.y, cur.x, i+1, idx, visited);
                dfs(idx+1, list, visited);
                removeCheck(cur.y, cur.x, i, idx, visited);
                removeCheck(cur.y, cur.x, i+1, idx, visited);
            }
        } else if( cur.number == 3) {
            for(int i=0; i<ARROW_DIRECTION; i++){
                addCheck(cur.y, cur.x, i%2, idx, visited);
                addCheck(cur.y, cur.x, i%2+2, idx, visited);
                dfs(idx+1, list, visited);
                removeCheck(cur.y, cur.x, i%2, idx, visited);
                removeCheck(cur.y, cur.x, i%2+2, idx, visited);
            }
        } else if( cur.number == 4) {
            for(int i=0; i<ARROW_DIRECTION; i++){
                addCheck(cur.y, cur.x, i%3, idx, visited);
                addCheck(cur.y, cur.x, i%2==0 ? 1 : 2, idx, visited);
                addCheck(cur.y, cur.x, i==0 ? 2 : 3, idx, visited);
                dfs(idx+1, list, visited);
                removeCheck(cur.y, cur.x, i%3, idx, visited);
                removeCheck(cur.y, cur.x, i%2==0 ? 1 : 2, idx, visited);
                removeCheck(cur.y, cur.x, i==0 ? 2 : 3, idx, visited);
            }
        } else if( cur.number == 5) {
            for(int i=0; i<ARROW_DIRECTION; i++){
                addCheck(cur.y, cur.x, i, idx, visited);
            }
            dfs(idx+1, list, visited);
            for(int i=0; i<ARROW_DIRECTION; i++){
                removeCheck(cur.y, cur.x, i, idx, visited);
            }
        }
    }

    static int getCount(int[][] visited){
        int count = 0;
        for(int i=0; i<N; i++){
            for(int j=0; j<M; j++){
                if(map[i][j] == 0 && visited[i][j] == 0){
                    count++;
                }
            }
        }
        return count;
    }

    static void removeCheck(int y, int x, int arrow, int cctvIdx, int[][] visited) {
        int nY = y + dy[arrow];
        int nX = x + dx[arrow];
        while(true) {
            if( nY < 0 || nY >= N || nX < 0 || nX >= M ) break; // 경로 밖 검사
            if( map[nY][nX] == 6 ) break;                       // 벽 검사
            visited[nY][nX] -= (1<<cctvIdx);                 // 비트로 방문 해제
            nY += dy[arrow];
            nX += dx[arrow];
        }
    }

    static void addCheck(int y, int x, int arrow, int cctvIdx, int[][] visited) {
        int nY = y + dy[arrow];
        int nX = x + dx[arrow];
        while(true) {
            if( nY < 0 || nY >= N || nX < 0 || nX >= M ) break; // 경로 밖 검사
            if( map[nY][nX] == 6 ) break;                       // 벽 검사
            visited[nY][nX] += (1<<cctvIdx);                    // 비트로 방문 표기
            nY += dy[arrow];
            nX += dx[arrow];
        }
    }

    static void makeList(ArrayList<CCTV> list) {
        for(int i=0; i<N; i++){
            for(int j=0; j<M; j++){
                if( 1 <= map[i][j] && map[i][j] <= 5) {
                    list.add(new CCTV(i,j,map[i][j]));
                }
            }
        }
    }

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        result = Integer.MAX_VALUE;
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        map = new int[N][M];
        for(int i=0; i<N; i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<M; j++){
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }
    }

    static class CCTV {
        int y;
        int x;
        int number;
        CCTV(int y, int x, int number) {
            this.y = y;
            this.x = x;
            this.number = number;
        }
    }
}