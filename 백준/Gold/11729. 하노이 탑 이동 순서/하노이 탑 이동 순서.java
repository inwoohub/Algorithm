import java.io.*;

public class Main {

    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        sb.append((1<<N)-1+"\n");
        hanoi(N, 1, 2, 3);
        System.out.print(sb);
    }

    static void hanoi(int N, int from, int temp, int to) {
        if(N==0) {
            return;
        }
        hanoi(N-1, from, to, temp);
        sb.append(from+" "+to+"\n");
        hanoi(N-1, temp, from, to);
    }
}