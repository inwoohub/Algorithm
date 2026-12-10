import java.io.*;
import java.util.*;
import java.math.*;

public class Main {

    static int N, M;
    static long[] arr;
    static long[] tree;
    static long[] lazy;
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        init();

        // 1. 구간합 트리 만들기
        tree = new long[N*4];
        makeTree(0, N-1, 1);

        // 2. 정답 탐색하기
        search();

        // 3. 정답 출력하기
        System.out.print(sb);
    }

    static void search() throws IOException {
        lazy = new long[N*4]; // 업데이트 지연용
        int type;
        int left;
        int right;
        long value;
        for(int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());
            type = Integer.parseInt(st.nextToken());
            left = Integer.parseInt(st.nextToken()) -1;
            right = Integer.parseInt(st.nextToken()) -1;
            
            // 1. 업데이트 해야하는 경우
            if( type == 1 ) {
                value = Long.parseLong(st.nextToken());
                updateTree(0, N-1, 1, left, right, value );
            }

            // 2. 구간 합을 탐색하는 경우
            else {
                sb.append( selectTree(0, N-1, 1, left, right) );
                sb.append("\n");
            }
        }
    }

    static void push(int start, int end, int node) {
        int child = end - start + 1;
        tree[node] = tree[node] + (lazy[node] * child);
        if(child > 1){
            lazy[node*2] += lazy[node];
            lazy[node*2+1] += lazy[node];
        }
        lazy[node] = 0;
    }

    static long selectTree(int start, int end, int node, int left, int right) {
        // 1. 구간 밖을 넘어간 경우
        if( right < start || left > end ) {
            return 0;
        }
        
        // 2. 처리하지 않은 lazy 가 존재하는 경우
        if(lazy[node] != 0){
            push(start, end, node);
        }

        // 2. 구간 내부인 경우
        if( left <= start && end <= right){
            return tree[node];
        }

        int mid = (start + end) / 2;
        return selectTree(start, mid, node*2, left, right)
                + ( selectTree(mid+1, end, node*2+1, left, right) );
    }

    static long updateTree(int start, int end, int node, int left, int right, long value) {
        // 1. 이전에 처리되지 않은 lazy 가 존재하는 경우 처리 - push 과정
        if(lazy[node] != 0) {
            push(start, end, node);
        }
        
        // 2. 업데이트 구간 밖 확인하기
        if( right < start || left > end ) {
            return tree[node];
        }

        // 2. 구간 내부인 경우
        if( left <= start && end <= right) {
            // 자식이 있다면 자식에게 lazy 전파
            if( start != end ) {
                lazy[node*2] += value;
                lazy[node*2+1] += value;
            }
            int child = end - start + 1;
            return tree[node] = tree[node] + (value*child); // 구간 한번에 갱신
        }

        // 3. 노드 도달하지 않은 경우는 계속 탐색
        int mid = (start+end) / 2;
        return tree[node] = updateTree(start, mid, node*2, left, right, value)
                             + updateTree(mid+1, end, node*2+1, left, right, value);
    }

    static long makeTree(int start, int end, int node) {
        if(start == end) {
            return tree[node] = arr[start];
        }

        int mid = (start + end) / 2;
        return tree[node] = makeTree(start, mid, node*2) + makeTree(mid+1, end, node*2+1);
    }

    static void init() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken()) + Integer.parseInt(st.nextToken());
        arr = new long[N];
        for(int i=0; i<N; i++){
            arr[i] = Long.parseLong(br.readLine());
        }
    }
}