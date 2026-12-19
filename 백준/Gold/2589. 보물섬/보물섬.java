import java.io.*;
import java.util.*;

public class Main {

    static int MAX;
    static int N, M;
    static char[][] arr;
    static int[] dy = {-1,1,0,0};
    static int[] dx = {0,0,-1,1};

    public static void main(String[] args) throws IOException {
        init();

        search();

        System.out.print(MAX);
    }

    static void search() {
        MAX = 0;
        ArrayDeque<int[]> q = new ArrayDeque<>();
        for(int i=0; i<N; i++) {
            for(int j=0; j<M; j++){
                if(arr[i][j] == 'L'){
                    q.offer(new int[]{i,j});
                }
            }
        }
        while(!q.isEmpty()) {
            int[] cur = q.poll();
            bfs(cur);
        }
    }

    static void bfs(int[] start) {
        ArrayDeque<int[]> q = new ArrayDeque<>();
        boolean[][] visited = new boolean[N][M];
        visited[start[0]][start[1]] = true;
        q.offer(new int[]{start[0], start[1], 0});
        
        while(!q.isEmpty()){ 
            int[] cur = q.poll();
            int cy = cur[0];
            int cx = cur[1];
            int count = cur[2];
            MAX = Math.max(MAX, count);

            for(int i=0; i<4; i++) {
                int ny = cy + dy[i];
                int nx = cx + dx[i];
                if(ny < 0 || nx < 0 || ny >= N || nx >= M) continue; // 벽밖
                if(visited[ny][nx]) continue; // 이미 방문
                if(arr[ny][nx] == 'W') continue; // 물 못감
                visited[ny][nx] = true; // 방문 처리
                q.offer(new int[]{ny, nx, count+1});
            } 
        }
    } 

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        arr = new char[N][M];
        for(int i=0; i<N; i++) {
            String input = br.readLine();
            for(int j=0; j<M; j++){
                arr[i][j] = input.charAt(j);
            }
        }
    }
}