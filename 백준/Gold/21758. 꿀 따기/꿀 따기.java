import java.io.*;
import java.util.*;

public class Main{

    static int N;
    static int[] arr, leftArr, rightArr;

    public static void main(String[] args) throws IOException {
        // 1. 입력값 초기화
        init();

        // 2. 우측누적합 및 좌측누적합 배열 만들기
        makeArr();

        // 3. 정답 탐색 및 출력
        System.out.println(search());

    }

    static int search() {
        int MAX = 0;

        // 1. 벌 - 벌 - 벌집 인 경우
        for(int i=1; i<N-1; i++){
            // 1. 벌 - 벌 - 벌집 인 경우
            MAX = Math.max( MAX, (rightArr[N-1] - rightArr[i]) * 2 + rightArr[i-1] );
            // 2. 벌 - 벌집 - 벌 인 경우
            MAX = Math.max( MAX, rightArr[i] + leftArr[i] );
            // 3. 벌집 - 벌 - 벌 인 경우
            MAX = Math.max( MAX, (leftArr[0] - leftArr[i]) * 2 + leftArr[i+1] );
        }
        return MAX;
        }

    static void makeArr() {
        leftArr = new int[N];
        rightArr = new int[N];

        int leftSum = 0;
        int rightSum = 0;
        for(int i=1; i<N; i++){
            rightSum += arr[i];
            rightArr[i] = rightSum;
            leftSum += arr[N-1-i];
            leftArr[N-1-i] = leftSum;
        }
    }
    
    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());       
        arr = new int[N];
        for(int i=0; i<N; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }
    }
}