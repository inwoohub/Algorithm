import java.io.*;
import java.util.*;

public class Main {

    static int N, M;
    static ArrayList<Node>[] tree;
    static ArrayList<SearchNode> list;

    public static void main(String[] args) throws IOException{
        init();
        System.out.print(search());
    }

    static String search() {
        StringBuilder sb = new StringBuilder();
        boolean[] visited;
        Queue<Node> q;
        for(int testCase=0; testCase<list.size(); testCase++) {
            SearchNode searchNode = list.get(testCase);
            int start = searchNode.start;
            int end = searchNode.end;
            visited = new boolean[N+1];
            q = new ArrayDeque<>();

            q.offer(new Node(start, 0));
            visited[start] = true;

            while(!q.isEmpty()) {
                Node cur = q.poll();
                if(cur.node == end) {
                    sb.append(cur.distance+"\n");
                    break;
                }

                for(Node next : tree[cur.node]) {
                    if(visited[next.node]) continue;
                    q.offer(new Node(next.node, cur.distance + next.distance));
                    visited[next.node] = true;
                }
            }
        }
        return sb.toString();
    }

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        tree = new ArrayList[N+1];
        for(int i=0; i<=N; i++){
            tree[i] = new ArrayList<>();
        }
        int A;
        int B;
        int D;
        for(int i=0; i<N-1; i++){
            st = new StringTokenizer(br.readLine());
            A = Integer.parseInt(st.nextToken());
            B = Integer.parseInt(st.nextToken());
            D = Integer.parseInt(st.nextToken());
            tree[A].add(new Node(B,D));
            tree[B].add(new Node(A,D));
        }

        list = new ArrayList<>();
        for(int i=0; i<M; i++){
            st = new StringTokenizer(br.readLine());
            A = Integer.parseInt(st.nextToken());
            B = Integer.parseInt(st.nextToken());
            list.add(new SearchNode(A,B));
        }
    }

    static class SearchNode{
        int start;
        int end;
        SearchNode(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }

    static class Node{
        int node;
        int distance;
        Node(int node, int distance) {
            this.node = node;
            this.distance = distance;
        }
    }
}