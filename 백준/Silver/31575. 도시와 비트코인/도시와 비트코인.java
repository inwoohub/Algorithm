import java.io.*;
import java.util.*;

public class Main {

    static int N, M;
    static int[][] map;
    static int[] dy = {1,0};
    static int[] dx = {0,1};

    public static void main(String[] args) throws IOException {
        init();
        System.out.println(search());
    }

    static String search() {
        boolean[][] visited = new boolean[N][M];
        int y;
        int x;
        ArrayDeque<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{0,0});
        visited[0][0] = true;
        while(!q.isEmpty()){
            int[] cur = q.poll();
            y = cur[0];
            x = cur[1];
            for(int i=0; i<2; i++) {
                if(y+dy[i] >= N || x+dx[i] >= M || y+dy[i] < 0 || x+dx[i] < 0) continue;
                if(visited[ y+dy[i] ][ x + dx[i]] ) continue;
                visited[y+dy[i]][x+dx[i]] = true;
                if(map[y+dy[i]][x+dx[i]] == 0) continue;
                q.offer(new int[]{y+dy[i], x+dx[i]});
            }
        }
        return visited[N-1][M-1] ? "Yes" : "No";
    }

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());
        map = new int[N][M];
        for(int i=0; i<N; i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<M; j++){
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }
    }
}