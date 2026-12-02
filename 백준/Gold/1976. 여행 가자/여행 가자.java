import java.util.*;
import java.io.*;

public class Main {

    static int N, M;
    static ArrayList<Integer>[] list;
    static StringTokenizer st;

    public static void main(String[] args) throws IOException {
        init();
        System.out.println(search());
    }

    static String search() {
        int start = 0;
        boolean[] visited;
        // 1. 시작점 추출
        if(st.hasMoreTokens()){
            start = Integer.parseInt(st.nextToken());
        } else {
            return "NO";
        }

        // 2. 시작점으로 부터 bfs
        visited = new boolean[N+1]; // 방문 표기용
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.offer(start);
        while(!q.isEmpty()){
            int cur = q.poll();
            if(visited[cur]) continue;
            visited[cur] = true; // 방문 처리
            for(int next : list[cur]){
                if(visited[next]) continue; // 이미 방문한건 패스
                q.offer(next);
            }
        }

        // 3. 남은 경로 전부 방문했는지 확인
        while(st.hasMoreTokens()){
            if(!visited[Integer.parseInt(st.nextToken())]){
                return "NO";
            }
        }
        return "YES";
    }

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(br.readLine());
        list = new ArrayList[N+1];
        for(int i=0; i<=N; i++){
            list[i] = new ArrayList<>();
        }
        for(int i=0; i<N; i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<N; j++){
                int cur = Integer.parseInt(st.nextToken());
                if(cur == 1){
                    list[i+1].add(j+1);
                }
            }
        }
        st = new StringTokenizer(br.readLine());
    }   
}