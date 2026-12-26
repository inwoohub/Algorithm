import java.io.*;
import java.util.*;

public class Main {

    static int N, L;
    static int[][] arr;

    public static void main(String[] args) throws IOException {
        init();
        System.out.print(search());
    }

    static int search() {
        int answer = 0;
        boolean[] visited; // 경사로 설치 표기
        int pre = 0; // 이전 높이
        int cur = 0; // 현재 높이

        // 1. 가로 검사
        for(int i=0; i<N; i++) {
            visited = new boolean[N];

            for(int j=0; j<N; j++) {
                cur = arr[i][j];
                if(j==0) {
                    pre = cur;
                    continue;
                }
                if(2 <= Math.abs(pre - cur)){
                    break;
                }
                else if(cur == pre-1){
                    if(j+L > N) break;
                    boolean check = true;
                    for(int k=0; k<L; k++){
                        if(arr[i][j+k] != pre-1 || visited[j+k]){
                            check = false;
                            break;
                        }
                    }
                    if(check){
                        for(int k=0; k<L; k++) {
                            visited[j+k] = true;
                        }
                    } else {
                        break;
                    }
                }
                else if(cur == pre+1) {
                    if(j-L < 0) break;
                    boolean check = true;
                    for(int k=1; k<=L; k++){
                        if(arr[i][j-k] != cur-1 || visited[j-k]){
                            check = false;
                            break;
                        }
                    }
                    if(check) {
                        for(int k=1; k<=L; k++){
                           visited[j-k] = true;
                        }
                    }
                    else {
                        break;
                    }
                }
                pre = cur;
                if(j==N-1) {
                    answer++;
                }
            }
        }

        for(int j=0; j<N; j++) {
            visited = new boolean[N];
            for(int i=0; i<N; i++){
                cur = arr[i][j];
                if(i==0) {
                    pre = cur;
                    continue;
                }
                if(2 <= Math.abs(pre - cur)){
                    break;
                }
                else if(cur == pre-1){
                    if(i+L > N) break;
                    boolean check = true;
                    for(int k=0; k<L; k++){
                        if(arr[i+k][j] != pre-1 || visited[i+k]){
                            check = false;
                            break;
                        }
                    }
                    if(check){
                        for(int k=0; k<L; k++) {
                            visited[i+k] = true;
                        }
                    } else {
                        break;
                    }
                }
                else if(cur == pre+1) {
                    if(i-L < 0) break;
                    boolean check = true;
                    for(int k=1; k<=L; k++){
                        if(arr[i-k][j] != cur-1 || visited[i-k]){
                            check = false;
                            break;
                        }
                    }
                    if(check) {
                        for(int k=1; k<=L; k++){
                           visited[i-k] = true;
                        }
                    }
                    else {
                        break;
                    }
                }
                pre = cur;
                if(i==N-1) {
                    answer++;
                }            
            }
        }
        return answer;
    }

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        L = Integer.parseInt(st.nextToken());
        arr = new int[N][N];
        for(int i=0; i<N; i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<N; j++){
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }
    }
}