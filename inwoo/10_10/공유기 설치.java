import java.util.*;
import java.io.*;

class Main {

    static int N, C;
    static int[] arr;

    public static void main(String[] args) throws IOException {
        /* 초기화 */
        init();

        /* 문제 답 탐색 */
        int answer = search();

        /* 정답 출력 */
        System.out.println(answer);

    }

    static int search() {
        int result = 0;
        int left = arr[0];
        int right = arr[arr.length-1];
        int mid = 0;
        int count = 0;
        while(left < right) {
            mid = (right + left) / 2;
            count = getCount(mid);
            if(count >= C) {
                left = mid + 1;
                result = Math.max(result, mid);
            } else {
                right = mid;
            }
        }
        return result;
    }

    static int getCount(int mid) {
        int count = 1;
        int curIdx = 0;
        for(int i=1; i<N; i++){
            if(mid <= (arr[i] - arr[curIdx])){
                count++;
                curIdx = i;
            }
        }
        return count;
    }

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());
        arr = new int[N];
        for(int i=0; i<N; i++){
            arr[i] = Integer.parseInt(br.readLine());
        }
        Arrays.sort(arr);
    }
}