import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class i {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int last = arr[n - 1];

        for (int i = k; i < n; i++) {
            if (arr[i] != last) {
                bw.write("-1\n");
                bw.close();
                return;
            }
        }

        int right = -1;

        for (int i = n - 1; i >= 0; i--) {
            if (arr[i] == last) {
                right = i;
            } else {
                break;
            }
        }

        String ans = right >= k ? "-1\n" : right + "\n";
        bw.write(ans);

        br.close();
        bw.close();
    }
}