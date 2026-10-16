import java.util.*;

class Solution {
    
    static ArrayDeque<Long> qA;
    static ArrayDeque<Long> qB;
    static long total;
    static int MAX_COUNT;
    static long qA_Value;
    static long qB_Value;
    
    public int solution(int[] queue1, int[] queue2) {
        /* 사용할 큐 생성 및 초기화 */
        init(queue1, queue2);
        
        /* 최소 횟수 찾기 */
        int answer = search();
        
        /* 정답 반환하기 */
        return answer;
    }
    
    static int search() {
        // 1. 홀수라면 찾기 불가
        if(total % 2 != 0) return -1;
        int count = 0;
        long mid = total / 2;
        long value = 0;
        
        // 2. 큐에서 이동하며 정답 찾기
        while(true) {
            // 종료 조건1. (찾을 수 없는 경우)
            if(count > MAX_COUNT*2) return -1;
            
            // 중간 조건2. (찾은 경우)
            if(qA_Value == mid) return count;
            
            // 큰쪽에서 작은 쪽으로 옮기기
            if(qA_Value > qB_Value) {
                value = qA.poll();
                qB.offer(value);
                qA_Value -= value;
                qB_Value += value;
            } else {
                value = qB.poll();
                qA.offer(value);
                qB_Value -= value;
                qA_Value += value;
            }
            count++;
        }
    }
    
    static void init(int[] arrA, int[] arrB) {
        qA = new ArrayDeque<>();
        qB = new ArrayDeque<>();
        for(int element : arrA){
            qA.offer(1L * element);
            total += (1L*element);
        }
        qA_Value = total;
        for(int element : arrB){
            qB.offer(1L * element);
            total += (1L*element);
        }
        qB_Value = total - qA_Value;
        MAX_COUNT = qA.size() + qB.size();
    }
}