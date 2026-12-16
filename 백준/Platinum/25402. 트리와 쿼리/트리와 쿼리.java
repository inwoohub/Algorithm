import java.io.*;
import java.util.*;

public class Main {

    static int N, M;
    static ArrayList<Integer>[] tree;
    static int[] parent;
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        init();
        System.out.print(search());
    }

    static String search() throws IOException {
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;
        boolean[] use = new boolean[N+1];
        int[] child = new int[N+1];
        boolean[] visited = new boolean[N+1];
        int[] arr;
        int K;

        for(int TC=0; TC<M; TC++){
            st = new StringTokenizer(br.readLine());
            K = Integer.parseInt(st.nextToken());
            arr = new int[K];
            long answer = 0;
            int next;
            int total;

            Arrays.fill(child, 1);
            for(int i=0; i<K; i++){
                arr[i] = Integer.parseInt(st.nextToken());
                use[ arr[i] ] = true;
            }

            for(int i=0; i<=N; i++){
                parent[i] = i;
            }

            for(int cur : arr) {
                if(!use[cur]) continue;
                if(tree[cur].size() == 0) continue;
                next = tree[cur].get(0);
                if(!use[next]) continue;
                parent[cur] = find(next);
                child[parent[cur]] += child[cur];
            }

            for(int node : arr) {
                int p = find(node);
                if(visited[p]) continue;
                visited[p] = true;
                total = child[p];
                answer += (total*(total-1)/2);
            }
            sb.append(answer+"\n");
            
            for(int i=0; i<K; i++){
                use[arr[i]] = false;
                visited[arr[i]] = false;
                child[arr[i]] = 1;
            }
        }

        return sb.toString();
    }

    static int find(int A) {
        if(parent[A] == A) {
            return A;
        }
        return parent[A] = find(parent[A]);
    }

    static void init() throws IOException {
        StringTokenizer st;
        N = Integer.parseInt(br.readLine());
        ArrayList<Integer>[] list = new ArrayList[N+1];
        tree = new ArrayList[N+1];
        for(int i=0; i<=N; i++){
            list[i] = new ArrayList<>();
            tree[i] = new ArrayList<>();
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
        parent = new int[N+1];
        for(int i=1; i<=N; i++){
            parent[i] = i;
        }
        Queue<Integer> q = new ArrayDeque<>();
        boolean[] check = new boolean[N+1];
        check[1] = true;
        q.offer(1);
        while(!q.isEmpty()) {
            int cur = q.poll();
            for(int next : list[cur]) {
                if(check[next]) continue;
                check[next] = true;
                q.offer(next);
                tree[next].add(cur);
            }
        }
    }
}