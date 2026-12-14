import java.io.*;
import java.util.*;

public class Main {

    static int N, K, D; // N : 학생의 수, K : 알고리즘의 수, D : 실력 편차
    static ArrayList<Student> list; // 학생들의 실력과 알고리즘 리스트
    static int[] algorithm; // [알고리즘 번호] 해당 알고리즘을 아는 스터디 그룹에 속한 학생 수
    static int[][] student; // [학생 번호][알고리즘 번호] : 1이라면 해당 알고리즘을 알고있음

    public static void main(String[] args) throws IOException {
        /* 입력값 세팅 */
        init();
        /* 정답 출력 */
        System.out.print(search());
    }

    static int search() {
        int answer = 0; // 효율성 최고값

        // 1. 학생 실력을 오름차순으로 리스트 정렬
        Collections.sort( list, (a,b) -> Integer.compare(a.skill, b.skill) );
        
        // 2. 투포인터 초기화
        int left = 0; 

        // 3. 리스트 순회 시작
        for(int right=0; right<list.size(); right++) {
            Student leftStu = list.get(left);
            Student rightStu = list.get(right);

            // 3-1. 새로 들어온 학생의 알고리즘 추가
            for(int i=0; i<=K; i++){
                if( student[rightStu.number][i] == 1 ) {
                    algorithm[i]++;
                }
            }
            
            // 3-2. 실력 편차가 D 초과인 경우 (그룹원 제거 필요)
            if( rightStu.skill - leftStu.skill > D ) {
                while(left < right) {
                    Student leftStuB = list.get(left); // 조회
                    if( rightStu.skill - leftStuB.skill > D ) {
                        if(leftStuB.known > 0 ) {
                            for(int i=1; i<=K; i++) {
                                if( student[leftStuB.number][i] == 1) {
                                    algorithm[i]--; // 알고있던 알고리즘 제거
                                }
                            }
                        }
                        left++; // 좌측 그룹원 제거
                    } else {
                        break; // 실력 편차가 D 이하인 경우 종료
                    }
                }
            } 

            // 3-3. 효율성 갱신
            answer = Math.max( answer, getEfficiency(left, right));
        }
        return answer;
    }
    
    static int getEfficiency(int left, int right) {
        // 1. 현재 구성원 수
        int people = right - left + 1;

        // 2. 알고있는 알고리즘 & 모두 아는 알고리즘 수 구하기
        int algoA = 0;
        int algoB = 0;
        for(int i=1; i<K+1; i++){
            if( algorithm[i] > 0 ) {
                algoA++;
            }
            if( algorithm[i] == people ){
                algoB++;
            }
        }

        // 3. 효율성 구하기
        return (algoA - algoB) * people;
    }

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        D = Integer.parseInt(st.nextToken());
        algorithm = new int[K+1];
        list = new ArrayList<>();
        student = new int[N][K+1];

        for(int i=0; i<N; i++){
            st = new StringTokenizer(br.readLine());
            int M = Integer.parseInt(st.nextToken()); // 학생 i의 알고있는 알고리즘 수
            int d = Integer.parseInt(st.nextToken()); // 학생 i의 실력
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<M; j++){
                int algo = Integer.parseInt(st.nextToken()); // 알고있는 알고리즘
                student[i][algo] = 1;
            }
            // if( 0 < M ){
            //     st = new StringTokenizer(br.readLine());
            //     for(int j=0; j<M; j++){
            //         int algo = Integer.parseInt(st.nextToken()); // 알고있는 알고리즘
            //         student[i][algo] = 1;
            //     }
            // }
            list.add(new Student(i, d, M));
        }
    }

    static class Student {
        int number; // 학생 고유 번호
        int skill;  // 학생 실력
        int known;  // 알고있는 알고리즘 수
        Student(int number, int skill, int known) {
            this.number = number;
            this.skill = skill;
            this.known = known;
        }
    }
}