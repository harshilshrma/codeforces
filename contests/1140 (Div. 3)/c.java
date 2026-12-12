import java.io.*;
import java.util.StringTokenizer;
import java.util.PriorityQueue;
import java.util.Collections;

public class c {
    static class Pair {
        int val;
        int idx;

        public Pair(int a, int b) {
            this.val = a;
            this.idx = b;
        }
    }

    public static void solve(BufferedReader br, BufferedWriter bw) throws IOException {
        int n = Integer.parseInt(br.readLine());

        PriorityQueue<Pair> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b.val, a.val));
        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {
            maxHeap.offer(new Pair(Integer.parseInt(st.nextToken()), i));
        }

        int currIdx = 0;
        long dist = 0;
        while (maxHeap.size() > 0) {
            Pair top = maxHeap.poll();
            dist += Math.abs((long) currIdx - top.idx);
            currIdx = top.idx;
        }

        bw.write(dist + "\n");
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