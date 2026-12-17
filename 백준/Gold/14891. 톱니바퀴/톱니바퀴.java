import java.io.*;
import java.util.*;

public class Main {

    static int A_left;
    static int A_Right;
    static int B_left;
    static int B_Right;
    static int C_left;
    static int C_Right;
    static int D_left;
    static int D_Right;
    static int[][] arr; // 톱니바퀴 배열
    static int[][] problem;

    public static void main(String[] args) throws IOException {
        init();

        System.out.print(search());
    }

    static int search() throws IOException {
        // 톱니바퀴 4개 모두 인덱스 위치 초기화
        A_left = 6;
        A_Right = 2;
        B_left = 6;
        B_Right = 2;
        C_left = 6;
        C_Right = 2;
        D_left = 6;
        D_Right = 2;

        for(int i=0; i<problem.length; i++) {
            int target = problem[i][0];
            int direction = problem[i][1]; // 1: 시계, -1 : 반시계

            boolean checkA = false;
            boolean checkB = false;
            boolean checkC = false;
            boolean checkD = false;

            // 1번 시계가 처음 타겟인 경우
            if(target == 1) {
                checkA = true;
                if(arr[1][A_Right] != arr[2][B_left]) {
                    checkB = true;
                    if(arr[2][B_Right] != arr[3][C_left]){
                        checkC = true;
                        if(arr[3][C_Right] != arr[4][D_left]){
                            checkD = true;
                        }
                    }    
                }
                if(checkA) {
                    rotation(1, direction); // 1번 톱니바퀴 회전
                }
                if(checkB) {
                    rotation(2,(direction*(-1))); // 2번 톱니바퀴 회전    
                }
                if(checkC) {
                    rotation(3,(direction)); // 3번 톱니바퀴 회전    
                }
                if(checkD) {
                    rotation(4,(direction*(-1)));
                }
            }

            else if (target == 2) {
                checkB = true;
                if(arr[1][A_Right] != arr[2][B_left]){ // 다르면 1번 톱니바퀴 회전
                    checkA = true;
                }
                if(arr[2][B_Right] != arr[3][C_left]){
                    checkC = true;
                    if(arr[3][C_Right] != arr[4][D_left]){
                        checkD = true;
                    }
                }
                if(checkB) {
                    rotation(2, direction);
                }
                if(checkA) {
                    rotation(1,(direction*(-1)));
                }
                if(checkC) {
                    rotation(3,(direction*(-1)));
                }
                if(checkD) {
                    rotation(4,(direction));
                }                
            }

            else if (target == 3) {
                checkC = true;
                if(arr[3][C_Right] != arr[4][D_left]){
                    checkD = true;
                }                
                if(arr[2][B_Right] != arr[3][C_left]){ // 다르면 2번 톱니바퀴 회전
                    checkB = true;
                    if(arr[1][A_Right] != arr[2][B_left]){ // 다르면 1번 톱니바퀴 회전
                        checkA = true;
                    }
                }
                if(checkC) {
                    rotation(3, direction);
                }
                if(checkB) {
                    rotation(2,(direction*(-1)));
                }
                if(checkD) {
                    rotation(4,(direction*(-1)));
                }
                if(checkA) {
                    rotation(1,(direction));
                }                
            }

            else {
                checkD = true;
                if(arr[3][C_Right] != arr[4][D_left]) {
                    checkC = true;
                    if(arr[2][B_Right] != arr[3][C_left]){
                        checkB = true;
                        if(arr[1][A_Right] != arr[2][B_left]){
                            checkA = true;
                        }
                    }    
                }

                if(checkD) {
                    rotation(4, direction); // 1번 톱니바퀴 회전
                }
                if(checkC) {
                    rotation(3,(direction*(-1))); // 2번 톱니바퀴 회전    
                }
                if(checkB) {
                    rotation(2,(direction)); // 3번 톱니바퀴 회전    
                }
                if(checkA) {
                    rotation(1,(direction*(-1)));
                }
            }
        }

        int answer = 0;
        if(arr[1][(A_left+2)%8] == 1){
            answer+=1;
        }
        if(arr[2][(B_left+2)%8] == 1){
            answer+=2;
        }
        
        if(arr[3][(C_left+2)%8] == 1){
            answer+=4;
        }
        if(arr[4][(D_left+2)%8] == 1){
            answer+=8;
        }

        return answer;
    }

    static void rotation(int target, int direction) {
        if(target == 1){
            if(direction==-1){
                A_left = (A_left+1) % 8;   // 회전
                A_Right = (A_Right+1) % 8; // 회전
            }
            else {
                if(A_left==0){
                    A_left = 7;
                } else {
                    A_left--;
                }
                if(A_Right==0){
                    A_Right = 7;
                } else {
                    A_Right--;
                }
            }
        }
        else if (target == 2){
            if(direction==-1){
                B_left = (B_left+1) % 8;   // 회전
                B_Right = (B_Right+1) % 8; // 회전
            }
            else {
                if(B_left==0){
                    B_left = 7;
                } else {
                    B_left--;
                }
                if(B_Right==0){
                    B_Right = 7;
                } else {
                    B_Right--;
                }
            }
        }
        else if(target == 3){
            if(direction==-1){
                C_left = (C_left+1) % 8;   // 회전
                C_Right = (C_Right+1) % 8; // 회전
            }
            else {
                if(C_left==0){
                    C_left = 7;
                } else {
                    C_left--;
                }
                if(C_Right==0){
                    C_Right = 7;
                } else {
                    C_Right--;
                }
            }
        }
        else {
            if(direction==-1){
                D_left = (D_left+1) % 8;   // 회전
                D_Right = (D_Right+1) % 8; // 회전
            }
            else {
                if(D_left==0){
                    D_left = 7;
                } else {
                    D_left--;
                }
                if(D_Right==0){
                    D_Right = 7;
                } else {
                    D_Right--;
                }
            }
        }
    }

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        arr = new int[5][8];

        for(int i=1; i<=4; i++){
            String input = br.readLine();
            for(int j=0; j<8; j++) {
                arr[i][j] = input.charAt(j)-'0';
            }
        }
        int K = Integer.parseInt(br.readLine());
        problem = new int[K][2];
        StringTokenizer st;
        int A;
        int B;
        for(int i=0; i<K; i++){
            st = new StringTokenizer(br.readLine());
            A = Integer.parseInt(st.nextToken());
            B = Integer.parseInt(st.nextToken());
            problem[i][0] = A;
            problem[i][1] = B; 
        }
    }
}