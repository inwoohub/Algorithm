import java.io.*;
import java.util.*;

public class Main {

    static int N;
    static int[][] arr; // 연결 정보

    public static void main(String[] args) throws IOException {
        init();

        System.out.print(search());
    }

    static int search() {
        int MIN = Integer.MAX_VALUE;        // 정답 사용
        int[][] dp = new int[N][1<<N];      // [현재위치][이때까지 방문했던 지점 체크]
        for(int i=0; i<N; i++){
            Arrays.fill(dp[i], Integer.MAX_VALUE); // 방문하지 않은 지점은 (int) 최대값으로 초기화    
        }
        dp[0][1<<0] = 0; // 시작점 세팅 (0번 지점부터)

        int count = 0;

        // 1. 모두 방문하며 최단 경로로 방문
        for(int mask=0; mask<(1<<N); mask++ ){                     // 전부 방문 (down-top) 순회
            for(int cur=0; cur<N; cur++){                          // 현재 위치
                if( ((1<<cur) & mask) == 0 ) continue;             // 현재 방문 경로에 현재 위치 없음
                if( dp[cur][mask] == Integer.MAX_VALUE ) continue; // 오버플로 방지
                for(int next=0; next<N; next++){                   // 현재 -> 다음 방문 위치
                    if( (mask & (1<<next)) > 0) continue;          // 이미 방문 했음
                    if(arr[cur][next] == 0) continue;              // 다음 경로 없음    
                    int nextMask = (mask | (1<<next));             // 다음 경로
                    dp[next][nextMask] = Math.min( (dp[next][nextMask]),(dp[cur][mask] + arr[cur][next]) ); // 최단 거리 갱신
                }
            }
        }
        
        // 2. 0으로 시작하였으니 0으로 다시 돌아오는 값 중 최소값
        for(int i=1; i<N; i++){
            if(dp[i][(1<<N)-1] == Integer.MAX_VALUE) continue; // 오버플로 방지
            if(arr[i][0] == 0) continue; // 길 없음
            MIN = Math.min( MIN, dp[i][(1<<N)-1] + arr[i][0] );
        }
        return MIN;
    }

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        StringTokenizer st;
        arr = new int[N][N];
        for(int i=0; i<N; i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<N; j++){
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }
    }
}