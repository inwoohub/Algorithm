import java.io.*;
import java.util.*;

public class Main{

    static int input;

    public static void main(String[] args) throws IOException {
        /* 초기화 */
        init();

        /* N번째 감소하는 수 찾기 */
        String answer = searchDecrease();

        /* 정답 */
        System.out.println(answer);
    }

    static String searchDecrease() {
        String result = "-1";
        int count = 0;
        Queue<String> q = new LinkedList<>();
        for(int i=0; i<10; i++){
            q.offer(String.valueOf(i));
        }

        while(!q.isEmpty()){
            if(count==input) {
                return q.poll();
            }
            String cur = q.poll();
            count++;
            int curLast = cur.charAt(cur.length()-1)-'0';
            for(int i=0; i<curLast; i++){
                q.offer(cur+String.valueOf(i));
            }
        }
        return result;
    }

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        input = Integer.parseInt(br.readLine());
    }
}