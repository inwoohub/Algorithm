import java.io.*;
import java.util.*;

public class Main {

  public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N+2];
        for(int i=0; i<=N; i++){
            arr[i] = i;
        }
        arr[N+1] = 1;

        StringBuilder sb = new StringBuilder();
        sb.append(N).append("\n");
        sb.append(1+" ");

        int idx = 1;

        for(int i=0; i<N-1; i++){
            idx = (idx%N);
            if(N % 3 == 0){
                if(i==0) {
                    idx = N;
                    sb.append(arr[idx]+" ");
                    continue;
                }
                if(i%3==0){
                    idx--;
                    sb.append(arr[idx]+" ");
                } else if(i%3==1) {
                    idx += 2;
                    sb.append(arr[idx]+" ");
                } else {
                    idx += 2;
                    sb.append(arr[idx]+" ");
                }
            } else if(N % 3 == 1){
                if(i%3==0){
                    idx += 2;
                    sb.append(arr[idx]+" ");
                } else if(i%3==1) {
                    idx--;
                    sb.append(arr[idx]+" ");
                } else {
                    idx+=2;
                    sb.append(arr[idx]+" ");
                }
            } else {
                if(i==0) {
                    idx++;
                    sb.append(arr[idx]+" ");
                    continue;
                }
                if(i%3==0){
                    idx += 2;
                    sb.append(arr[idx]+" ");
                } else if(i%3==1) {
                    idx += 2;
                    sb.append(arr[idx]+" ");
                } else {
                    idx--;
                    sb.append(arr[idx]+" ");
                }
            }
        }
        sb.append(1);
        System.out.print(sb);
    }
}