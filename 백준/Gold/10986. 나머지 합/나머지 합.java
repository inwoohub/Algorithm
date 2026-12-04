import java.util.*;
import java.io.*;

public class Main{

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());

        int[] count = new int[m]; // 나머지가 이때까지 나온 수
        count[0] = 1;             // 시작값 '0' 임으로 1 세팅
        long num = 0;
        long answer = 0;
        
        for(int i=0; i<n; i++){
            num = (num + Long.parseLong(st.nextToken())) % m;
            // 과거 나머지가 num 인 경우 더하기
            answer += count[(int) num];

            // 방금 나머지가 한번 더 나왔음으로 추가
            count[(int) num]++;
        }
        // 정답 출력
        System.out.print(answer);
    }
}