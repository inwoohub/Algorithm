import java.io.*;
import java.util.*;

public class Main {

    static int N;
    static int[] arr;

    public static void main(String[] args) throws IOException {
        init();
        System.out.print(search());
    }  

    static int search() {
        int count = 0;
        Arrays.sort(arr);

        for(int i=0; i<N; i++){
            int cur = arr[i];

            int left = 0;
            int right = N-1;

            while(left<right) {
                if(left == i){
                    left++;
                    continue;
                }
                if(right == i){
                    right--;
                    continue;
                }
                if(cur == arr[left] + arr[right]) {
                    count++;
                    break;
                }
                if(cur < arr[left] + arr[right]) {
                    right--;
                }
                else {
                    left++;
                }
            }
        }
        return count;
    }

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        arr = new int[N];
        st = new StringTokenizer(br.readLine());
        for(int i=0; i<N; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }
    }
}