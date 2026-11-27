import java.util.*;
import java.io.*;

public class Main{

    static int N, teasu, P;
    static ArrayList<Integer> list = new ArrayList<>();
    static StringBuilder sb = new StringBuilder();
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        // 1. 입력값 받기
        init();

        // 2. 정답 찾기
        search();

        // 3. 정답 출력
        System.out.println(sb);
    }

    static void search() {
        // 방어 로직
        if(N == 0){
            sb.append(1);
            return;
        }
        
        // 1. 내림차순으로 정렬하기
        Collections.sort(list, (a,b) -> Integer.compare(b,a));

        // 2. 앞에서부터 순회하며 등수계산
        int point;
        int checkRank = -1;
        for(int rank=0; rank<N; rank++){
            point = list.get(rank); // 현재 등수의 점수

            if(teasu == point && checkRank == -1){     // 태수의 점수와 같은 경우
                checkRank = rank+1;
            }
            
            if(teasu > point){      // 태수의 점수가 더 큰 경우
                if(checkRank != -1){
                    sb.append(checkRank);
                    return;
                }
                sb.append(rank+1);
                return;
            }
        }
        if(P > N){
            if(checkRank != -1){
                sb.append(checkRank);
                return;
            }
            sb.append(N+1);
            return;
        }
        sb.append(-1);
        return;
    }

    static void init() throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        teasu = Integer.parseInt(st.nextToken());
        P = Integer.parseInt(st.nextToken());
        if(N == 0){
            return;
        }
        st = new StringTokenizer(br.readLine());
        for(int i=0; i<N; i++){
            list.add(Integer.parseInt(st.nextToken()));
        }
    }
}