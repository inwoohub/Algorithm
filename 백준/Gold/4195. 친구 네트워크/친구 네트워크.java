/*
문제 분석
1. 두 사람의 친구 네트워크에 몇 명이 있는지 구하기
2. 친구 네트워크란 친구 관계만으로 이동할 수 있는 사이

풀이
- <이름, Number> 형태로 변경
- ArrayList를 활용하여 Number로 친구 수 연동
- 두개 수 중 부모가 같은지 확인하기 (Union - Find)
-- 부모가 같다면 스테이 (부모의 value 출력)
-- 부모가 다르다면 더 큰 수를 가지고 있는쪽에 붙기 (합치고 나서 부모의 value 출력)
*/

import java.io.*;
import java.util.*;

public class Main{

    static int[] values; // 네트워크 수
    static int[] parent; // 부모
    static HashMap<String, Integer> map; // 이름 -> Number 매핑기
    static ArrayList<Integer>[] list; // 연결 정보
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        int testCase = Integer.parseInt(br.readLine()); // 테스트 케이스 수
        // 테스트 케이스 만큼 반복
        for(int tC=0; tC<testCase; tC++){
            // 탐색
            search();
        }
        // 결과 출력
        System.out.println(sb);
    }

    static void search() throws IOException {
        // 1. 객체 생성
        StringTokenizer st;
        int F = Integer.parseInt(br.readLine());
        values = new int[F*2];
        parent = new int[F*2];
        map = new HashMap<>();
        list = new ArrayList[F*2];
        int count = 0;

        // 2. ArrayList 배열 초기화
        for(int i=0; i<F*2; i++){
            list[i] = new ArrayList<>();
        }

        // 2. 부모는 모두 자기자신으로 초기화
        for(int i=0; i<F*2; i++){
            parent[i] = i;
        }

        // 3. values 는 초기세팅 1로 초기화 (본인 스스로)
        Arrays.fill(values, 1);

        // 4. 친구 사이 입력 받기
        String nameA;
        String nameB;
        int A;
        int B;
        int parentA;
        int parentB;
        int valueA;
        int valueB;
        for(int i=0; i<F; i++){
            st = new StringTokenizer(br.readLine()); // 친구 입력 받기
            nameA = st.nextToken();
            nameB = st.nextToken();

            A = map.getOrDefault(nameA, -1);
            // A가 처음 보는 친구인 경우
            if(A==-1){
                A = count;
                map.put(nameA, count++);
            }
            B = map.getOrDefault(nameB, -1);
            // A가 처음 보는 친구인 경우
            if(B==-1){
                B = count;
                map.put(nameB, count++);
            }

            // A와 B의 부모 탐색
            parentA = find(A);
            parentB = find(B);

            // 4-1. 두 부모가 같은 경우
            if(parentA == parentB){
                sb.append( values[parentA] +"\n");
            } 
            // 4-2. 두 부모가 다른 경우
            else {
                // 4-3. value 조회
                valueA = values[parentA];
                valueB = values[parentB];

                // 4-4. valueA가 같다면 크다면 valueA로 합치기
                if(valueA >= valueB){
                    valueA += valueB;          // 친구 수 통합
                    values[parentA] = valueA;
                    parent[parentB] = parentA; // B의 부모 -> A의 부모 연결
                    sb.append(valueA+"\n");
                } else {
                    valueB += valueA;          // 친구 수 통합
                    values[parentB] = valueB;
                    parent[parentA] = parentB; // A의 부모 -> B의 부모 연결
                    sb.append(valueB+"\n");                    
                }
            }
        }
    }
    
    static int find(int A){
        if(parent[A] == A){
            return A;
        }
        return parent[A] = find(parent[A]);   
    }
}