import java.util.*;
import java.io.*;

class Main{

    static int city;     // 도시 개수 1 2 4 8
    static int[][] dist; // 도시 거리

    public static void main(String[] args)throws IOException {
        /* 초기 데이터 입력 받기 */
        init();

        /* 거리 탐색하기 */
        int result = TSP();

        /* 정답 출력하기 */
        System.out.println(result);
    }

    /* 거리 탐색하기 */
    static int TSP() {
        int[][] arr = new int[city][ (1<<city) ]; // [현재 위치][이전 방문 체크]
        for(int i=0; i<city; i++){                // 배열 초기화
            Arrays.fill(arr[i], Integer.MAX_VALUE);
        }
        arr[0][(1<<0)] = 0;                       // 시작점 초기화
        for(int mask=0; mask<(1<<city); mask++) {
            for(int cur=0; cur<city; cur++) {
                if( arr[cur][mask] == Integer.MAX_VALUE ) continue; // 오버플로 방지
                if( (mask & (1<<cur)) == 0 ) continue;              // 방문 체크의 현 위치 포함 안됨
                for(int next=0; next<city; next++) {
                    if( (mask & (1<<next)) != 0 ) continue;         // 이미 방문했던 길
                    if(dist[cur][next] == 0) continue;              // 길이 존재하지 않음
                    int nextMask = (mask | (1<<next));              // 다음 경로 체크
                    arr[next][nextMask] = Math.min(arr[next][nextMask], arr[cur][mask] + dist[cur][next]); // 더 짧은 경로로 갱신
                }
            }
        }
        int result = Integer.MAX_VALUE;
        for(int i=1; i<city; i++){
            if( arr[i][(1<<city)-1] == Integer.MAX_VALUE) continue;       // 오버플로 방지
            if(dist[i][0] == 0) continue;                                 // 길 없음
            result = Math.min( result, arr[i][(1<<city)-1] + dist[i][0]); // 0번 지점을 제외하고 모든 지점에서 돌아가는 경우 최소값
        }
        return result;
    }

    /* 초기 데이터 입력 받기 */
    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        city = Integer.parseInt(st.nextToken());
        dist = new int[city][city];
        for(int i=0; i<city; i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<city; j++){
                dist[i][j] = Integer.parseInt(st.nextToken());
            }
        }
    }
}