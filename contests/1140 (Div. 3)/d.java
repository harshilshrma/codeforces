import java.io.*;
import java.util.StringTokenizer;

public class c {
    public static void solve(BufferedReader br, BufferedWriter bw) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int x = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        long[] arr = new long[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Long.parseLong(st.nextToken());
        }

        StringBuilder str = new StringBuilder();
        boolean possible = true;
        str.append('-');

        for (int i = 1; i < n; i++) {
            long prev = arr[i - 1];
            long best = Long.MAX_VALUE;
            char op = '?';

            if (arr[i] >= prev) { 
                best = arr[i]; 
                op = '-'; 
            }

            long p = arr[i] + x;
            if (p >= prev && p < best) { 
                best = p; 
                op = '+'; 
            }

            long m = arr[i] * x;              
            if (m >= prev && m < best) { 
                best = m; 
                op = '*'; 
            }

            if (op == '?') { 
                possible = false; 
                break; 
            }

            arr[i] = best;
            str.append(op);
        }
        
        bw.write(possible ? str.toString() : "-1");
        bw.write("\n");
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int t = Integer.parseInt(br.readLine());
        while(t-- > 0) {
            solve(br, bw);
        }

        br.close();
        bw.close();
    }
}