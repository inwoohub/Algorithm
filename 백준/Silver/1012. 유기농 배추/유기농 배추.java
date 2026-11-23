import java.util.*;
import java.io.*;

public class Main{

    static int tC;
    static int N, M, K;
    static int[][] arr;
    static int[] dy = {-1,1,0,0};
    static int[] dx = {0,0,-1,1};
    static StringBuilder sb = new StringBuilder();
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        tC = getTestCaseCount();
        for(int t=0; t<tC; t++){
            init();
            sb.append(search()+"\n");
        }
        System.out.println(sb);
    }

    static String search() {
        int count = 0;
        boolean[][] visited = new boolean[M][N];
        ArrayDeque<int[]> q = new ArrayDeque<>();
        for(int i=0; i<M; i++){
            for(int k=0; k<N; k++){
                if(visited[i][k] || arr[i][k] == 0) continue;
                q.offer(new int[]{i,k});
                count++;
                while(!q.isEmpty()) {
                    int[] cur = q.poll();
                    int cy = cur[0];
                    int cx = cur[1];
                    visited[cy][cx] = true;
                    for(int j=0; j<4; j++){
                        if(cy + dy[j]<0 || cy + dy[j]>=M || cx + dx[j]<0 || cx + dx[j] >= N ) continue;
                        if(visited[cy + dy[j]][cx + dx[j]]) continue;
                        if(arr[cy + dy[j]][cx + dx[j]] == 1){
                            q.offer(new int[]{cy + dy[j], cx + dx[j]});
                        }
                        visited[cy + dy[j]][cx + dx[j]] = true;
                    }
                }
            }
        }
        return String.valueOf(count);
    }

    static void init() throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        M = Integer.parseInt(st.nextToken()); // 가로
        N = Integer.parseInt(st.nextToken()); // 세로
        K = Integer.parseInt(st.nextToken()); // 배추 위치
        arr = new int[M][N];
        for(int i=0; i<K; i++){
            st = new StringTokenizer(br.readLine());
            int A = Integer.parseInt(st.nextToken());
            int B = Integer.parseInt(st.nextToken());
            arr[A][B] = 1; // 배추 표시
        }
    }

    static int getTestCaseCount() throws IOException {
        return Integer.parseInt(br.readLine());
    }
}