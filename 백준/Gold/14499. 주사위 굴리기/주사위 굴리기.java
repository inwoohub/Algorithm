import java.io.*;
import java.util.*;

public class Main {

    static int N, M, x, y, K;
    static int[][] arr;
    static ArrayList<Integer> list;
    static int A, B, C, D, E, F;

    public static void main(String[] args) throws IOException {
        init();
        System.out.print(search());
    }

    static String search() {
        StringBuilder sb = new StringBuilder();
        int[] dice = new int[7];
        A = 1;
        B = 2;
        C = 5;
        D = 6;
        E = 4;
        F = 3;
        int[] dy = {0,0,0,-1,1};
        int[] dx = {0,1,-1,0,0};
        int cy = y;
        int cx = x;
        int ny;
        int nx;

        for(int next : list) {
            ny = cy + dy[next];
            nx = cx + dx[next];
            if(ny<0 || nx<0 || ny>=N || nx>=M) continue;
            moveDice(next);
            cy = ny;
            cx = nx;
            if(arr[cy][cx] == 0) arr[cy][cx] = dice[D];
            else {
                dice[D] = arr[cy][cx];
                arr[cy][cx] = 0;
            }
            sb.append(dice[A])
                .append("\n");
        }
        return sb.toString();
    }

    static void moveDice(int direction) {
        int stay = A;
        if(direction == 1) {
            A = F;
            F = D;
            D = E;
            E = stay;
        }
        else if (direction == 2){
            A = E;
            E = D;
            D = F;
            F = stay;
        }
        else if (direction == 3) {
            A = B;
            B = D;
            D = C;
            C = stay;
        }
        else {
            A = C;
            C = D;
            D = B;
            B = stay;
        }
    }

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        y = Integer.parseInt(st.nextToken());
        x = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        arr = new int[N][M];
        for(int i=0; i<N; i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<M; j++){
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        list = new ArrayList<>();
        st = new StringTokenizer(br.readLine());
        while(st.hasMoreTokens()){
            list.add(Integer.parseInt(st.nextToken()));
        }
    }
}