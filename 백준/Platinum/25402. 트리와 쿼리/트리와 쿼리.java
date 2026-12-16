import java.io.*;
import java.util.*;

public class Main {

    static int N, M;
    static ArrayList<Integer>[] list;
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        init();
        System.out.print(search());
    }

    static String search() throws IOException {
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;
        int K;
        boolean[] use; // 원소 표기 용도
        int[] arr; // 원소
        boolean[] visited; // 방문 표기
        ArrayList<Integer> network;

        for(int TC=0; TC<M; TC++){
            // 1. K 및 arr 세팅
            st = new StringTokenizer(br.readLine());
            K = Integer.parseInt(st.nextToken());
            use = new boolean[N+1];
            visited = new boolean[N+1];
            arr = new int[K];
            for(int i=0; i<K; i++){
                arr[i] = Integer.parseInt(st.nextToken());
                use[ arr[i] ] = true; // 사용 표기
            }

            // 2. arr 배열에 있는 원소를 가지고 네트워크 만들기
            network = new ArrayList<>();
            for(int i=0; i<arr.length; i++){
                int count = 0;
                
                // 2-1. 이미 해당 원소 네트워크에 포함된 경우 패스
                if(visited[arr[i]]) continue;

                // 2-2. 첫 방문 시 해당 원소로부터 bfs 탐색
                ArrayDeque<Integer> q = new ArrayDeque<>();
                q.offer(arr[i]);
                visited[arr[i]] = true;
                count++;
                while(!q.isEmpty()){
                    int cur = q.poll();
                    for(int next : list[cur]) {
                        if(!use[next]) continue; // use 배열에 없는 경우 넘어가기
                        if(visited[next]) continue; // 이미 방문한 경우 넘어가기
                        visited[next] = true; // 방문 처리
                        count++; // 네트워크에 개수 증가
                        q.offer(next);
                    }
                }
                
                // 2-3. 네트워크에 추가하기
                network.add(count);
            }
            // 3. 네트워크에서 꺼내서 값 구하기
            int answer = 0;
            for(int net : network) {
                answer = answer + (net * (net-1) / 2 );
            }
            sb.append(answer+"\n");
        }
        return sb.toString();
    }

    static void init() throws IOException {
        StringTokenizer st;
        N = Integer.parseInt(br.readLine());
        list = new ArrayList[N+1];
        for(int i=0; i<=N; i++){
            list[i] = new ArrayList<>();
        }
        int A;
        int B;
        for(int i=0; i<N-1; i++) {
            st = new StringTokenizer(br.readLine());
            A = Integer.parseInt(st.nextToken());
            B = Integer.parseInt(st.nextToken());
            list[A].add(B);
            list[B].add(A);
        }
        M = Integer.parseInt(br.readLine());
    }
}