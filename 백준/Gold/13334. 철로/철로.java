import java.io.*;
import java.util.*;

public class Main {

    static int N;
    static int DISTANCE;
    static ArrayList<int[]> list;

    public static void main(String[] args) throws IOException {
        init();

        System.out.print(search());
    }

    static int search() {
        int answer = 0;

        // 1. list 끝점을 기준으로 오름차순 정렬하기
        Collections.sort(list, (a,b) -> {
            if(a[1]==b[1]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        // 2. 시작값 설정
        int left;
        int right;

        // 3. (좌측 기준) 우선순위 큐 생성
        PriorityQueue<int[]> pq = new PriorityQueue<>( (a,b) -> Integer.compare(a[0], b[0]));

        // 4. list 를 순회하며 탐색
        for(int[] arr : list) {

            right = arr[1];
            left = arr[1] - DISTANCE;
            pq.offer(arr);

            while(!pq.isEmpty()) {
                if( pq.peek()[0] < left ){
                    pq.poll();
                } else {
                    break;
                }
            }
            answer = Math.max(answer, pq.size());
        }
        return answer;
    }

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        int A;
        int B;

        N = Integer.parseInt(br.readLine());
        list = new ArrayList<>();

        for(int i=0; i<N; i++){
            st = new StringTokenizer(br.readLine());
            A = Integer.parseInt(st.nextToken());
            B = Integer.parseInt(st.nextToken());
            list.add(new int[]{Math.min(A,B), Math.max(A,B)});    
        }
        DISTANCE = Integer.parseInt(br.readLine());
    }
}