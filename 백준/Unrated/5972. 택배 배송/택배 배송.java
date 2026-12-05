import java.util.*;
import java.io.*;

public class Main{

    static int N, M;
    static ArrayList<Node>[] list;
    static PriorityQueue<PQNode> pq;

    public static void main(String[] args) throws IOException {
        // 1. 입력값 받으며 초기화
        init();

        // 2. 최단 비용의 경로의 비용 정답 출력
        System.out.println(search());
    }

    static int search() {
        pq = new PriorityQueue<>((a,b) -> Integer.compare(a.total+a.value, b.total+b.value));
        int[] visited = new int[N+1];
        Arrays.fill(visited, -1);
        pq.offer(new PQNode(1,0,0));
        while(!pq.isEmpty()){
            PQNode cur = pq.poll();
            if(visited[cur.node]==-1){
                visited[cur.node] = cur.value  + cur.total;
            }
            else if (visited[cur.node] <= cur.value + cur.total) {
                continue;
            }
            else{
                visited[cur.node] = cur.value + cur.total;
            }
            for(Node next : list[cur.node]) {
                if(visited[next.node]==-1){
                    pq.offer(new PQNode(next.node, next.value, visited[cur.node]));
                    continue;
                }
                else if(visited[next.node] <= next.value + visited[cur.node]){
                    continue;
                }
                pq.offer(new PQNode(next.node, next.value, visited[cur.node]));
            }
        }
        return visited[N];
    }

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());        
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        list = new ArrayList[N+1];
        for(int i=0; i<=N; i++){
            list[i] = new ArrayList<>();
        }
        for(int i=0; i<M; i++){
            st = new StringTokenizer(br.readLine());
            int nodeA = Integer.parseInt(st.nextToken());
            int nodeB = Integer.parseInt(st.nextToken());
            int value = Integer.parseInt(st.nextToken());
            list[nodeA].add(new Node(nodeB, value));
            list[nodeB].add(new Node(nodeA, value));
        }
    }

    static class PQNode{
        int node;
        int value;
        int total;
        PQNode(int node, int value, int total){
            this.node = node;
            this.value = value;
            this.total = total;
        }
    }

    static class Node{
        int node;
        int value;
        Node(int node, int value){
            this.node = node;
            this.value = value;
        }
    }
}