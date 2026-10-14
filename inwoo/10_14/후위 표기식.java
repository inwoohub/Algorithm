import java.io.*;
import java.util.*;

public class Main{

    static String input;

    public static void main(String[] args) throws IOException {
        /* 초기화 */
        init();

        /* 후위표현식 찾기 */
        String answer = searchPostFix();

        /* 정답 */
        System.out.println(answer);
    }

    static String searchPostFix() {
        StringBuilder sb = new StringBuilder();

        // 1. 문자열 길이
        int strLen = input.length();

        // 2. 스택 자료구조 생성
        Stack<Character> stack = new Stack<>();

        for(int i=0; i<strLen; i++){
            char cur = input.charAt(i);
            if( cur != '(' && cur != ')' && cur != '+' && cur != '-' && cur != '*' && cur != '/' ){
                sb.append(cur);
            }
            else {
                if( cur == '(' ){
                    stack.push(cur);
                } else if (cur == ')') {
                    while(!stack.isEmpty()){
                        char c = stack.pop();
                        if(c == '('){
                            break;
                        }
                        sb.append(c);
                    }
                }
                else {
                    while(!stack.isEmpty() && (rank(stack.peek()) >= (rank(cur)))){
                        sb.append(stack.pop());
                    }
                    stack.push(cur);
                }
            }
        }
        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }
        return sb.toString();
    }

    static int rank(Character c) {
        if (c=='-' || c=='+') return 1;
        else if( c=='*' || c=='/') return 2;
        return 0;
    }

    static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        input = br.readLine();
    }
}