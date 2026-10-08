import java.util.*;
import java.io.*;

public class Main {

    static int V, E;               // V : 정점의 개수, E : 간선의 개수
    static ArrayList<Node>[] list; // 노드의 연결 정보를 담는 리스트

    public static void main(String[] args) throws IOException {

        /* 초기 세팅 */
        init();

        /* 최소 가중치 탐색 */
        int result = search();

        /* 정답 */
        System.out.println(result);

    }

    static int search() {
        int result = 0; // 정답 반환 값

        // 1. 부모 노드 등록
        int[] parent = new int[V+1];

        // 2. 부모 노드 초기화
        parentInit(parent);

        // 3. 우선순위 큐 생성 (거리가 가까운 것부터 우선순위)
        PriorityQueue<Node> pq = new PriorityQueue<>( (a,b) -> Integer.compare(a.dist, b.dist));

        // 4. 시작점은 상관 없으니 1부터 시작
        for(Node next : list[1]) {
            pq.offer(next);
        }

        // 5. pq가 모두 소진될 때 까지 하나씩 꺼내면서 연결
        while(!pq.isEmpty()) {
            Node node = pq.poll();
            int pA = find(node.cur, parent);  // 현재 노드 부모 찾기
            int pB = find(node.next, parent); // 다음 노드 부모 찾기
            if(pA == pB) continue;            // 부모가 같은 경우 버리기
            result += node.dist;              // 부모가 다른 경우 연결
            union(pA, pB, parent);            // 부모 합치기
            for(Node next : list[node.next]){
                pA = find(next.cur, parent);
                pB = find(next.next, parent);
                if( pA != pB ) {
                    pq.offer(new Node(next.cur, next.next, next.dist));
                }
            }
        }
        return result;
    }

    static void union(int nodeA, int nodeB, int[] parent) {
        int pA = find(nodeA, parent);
        int pB = find(nodeB, parent);
        if(pA <= pB) {
            parent[pB] = pA;
            return;
        }
        parent[pA] = pB;
    }

    static int find(int node, int[] parent) {
        // 부모 찾을 시
        if(parent[node] == node) {
            return node;
        }
        // 부모 못 찾는 경우
        return parent[node] = find(parent[node], parent); // 경로 압축
    }

    static void parentInit(int[] parent) {
        for(int i=1; i<=V; i++){
            parent[i] = i; // 시작은 스스로가 부모
        }
    }

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        V = Integer.parseInt(st.nextToken());
        E = Integer.parseInt(st.nextToken());
        list = new ArrayList[V+1];
        for(int i=1; i<=V; i++) {
            list[i] = new ArrayList<>();
        }
        for(int i=0; i<E; i++) {
            st = new StringTokenizer(br.readLine());
            int nodeA = Integer.parseInt(st.nextToken()); // 노드 A
            int nodeB = Integer.parseInt(st.nextToken()); // 노드 B
            int dist = Integer.parseInt(st.nextToken());  // 거리
            list[nodeA].add(new Node(nodeA, nodeB, dist));// 양방향 매핑
            list[nodeB].add(new Node(nodeB, nodeA, dist));// 양방향 매핑
        }
    }

    static class Node {
        int cur;
        int next;
        int dist;
        Node(int cur, int next, int dist) {
            this.cur = cur;
            this.next = next;
            this.dist = dist;
        }
    }
}