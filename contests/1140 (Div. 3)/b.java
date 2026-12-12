import java.io.*;
import java.util.HashSet;
import java.util.List;
import java.util.StringTokenizer;

public class b {
    public static void solve(BufferedReader br, BufferedWriter bw) throws IOException {
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int mini = Integer.MAX_VALUE;

        HashSet<Integer> set = new HashSet<>(List.of(1, 3, 4, 6, 7, 9, 10, 12, 13, 15));
        for (int i = 0; i < n; i++) {
            int val = Integer.parseInt(st.nextToken());

            if (set.contains(val)) {
                mini = Math.min(mini, val);
            }
        }

        if (mini != Integer.MAX_VALUE) {
            bw.write(mini + "\n");
        } else {
            bw.write("-1\n");
        }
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