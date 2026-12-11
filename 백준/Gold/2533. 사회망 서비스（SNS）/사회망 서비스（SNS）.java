import java.io.*;
import java.util.*;

public class Main {

    static int N;
    static boolean[] visited;
    static int[][] dp;
    static ArrayList<Integer>[] list;

    public static void main(String[] args) throws IOException {
        init();

        System.out.print(search());
    }
    
    static int search() {
        visited = new boolean[N+1];
        dp = new int[N+1][2];
        dfs(1);
        return Math.min(dp[1][0], dp[1][1]);
    }

    static void dfs(int node) {
        visited[node] = true; // 방문 처리
        dp[node][0] = 0;      // 얼리어댑터 아님
        dp[node][1] = 1;      // 맞음

        for(int next : list[node]) {
            if(visited[next]) continue;
            dfs(next);
            dp[node][0] += dp[next][1]; // 본인이 0이라면 다음은 무조건1
            dp[node][1] += Math.min(dp[next][0], dp[next][1]);
        }
    }

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        list = new ArrayList[N+1];
    
        for(int i=0; i<=N; i++){
            list[i] = new ArrayList<>();
        }
        StringTokenizer st;
        int A;
        int B;
        for(int i=0; i<N-1; i++){
            st = new StringTokenizer(br.readLine());
            A = Integer.parseInt(st.nextToken());
            B = Integer.parseInt(st.nextToken());
            list[A].add(B);
            list[B].add(A);
        }
    }
}