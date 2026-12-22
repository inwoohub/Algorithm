import java.io.*;
import java.util.*;

public class Main {

    static int targetNumber, N;
    static int[] arr;

    public static void main(String[] args) throws IOException {
        init();
        System.out.println(search());
    }

    static String search() {
        // 1. arr 배열 정렬하기
        Arrays.sort(arr);

        // 2. arr[0] + arr[arr.lenth-1] 크기 만큼 배열 생성
        boolean[] visited = new boolean[(arr[N-2] + arr[N-1]+1)];
        int[] arrX = new int[(arr[N-2] + arr[N-1]+1)];
        int[] arrY = new int[(arr[N-2] + arr[N-1]+1)];

        // 3. arr의 조합으로 만들기
        int sumA;
        for(int i=0; i<N; i++){
            for(int j=i+1; j<N; j++) {
                sumA = arr[i]+arr[j];
                if(visited[sumA]) continue;
                visited[sumA] = true;
                arrX[sumA] = i;
                arrY[sumA] = j;
            }
        }

        // 4. a + b + c + d = targetNumber 찾기 sum = targetNumber - (arr[c] + arr[d])
        int sumB;
        for(int i=0; i<N; i++){
            for(int j=i+1; j<N; j++){
                sumA = arr[i] + arr[j];
                sumB = targetNumber - sumA;
                if(sumB<=0) continue;
                if(sumB > arr[N-2] + arr[N-1]) continue;
                if(!visited[sumB]) continue;
                if( i != arrX[sumB] && i != arrY[sumB] && j != arrX[sumB] && j != arrY[sumB]){
                    return "YES";
                }
            }
        }
        return "NO";
    }

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        targetNumber = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());
        arr = new int[N];
        st = new StringTokenizer(br.readLine());
        for(int i=0; i<N; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }
    }
}