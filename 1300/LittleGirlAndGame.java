import java.io.*;

public class a {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        String s = br.readLine();
        int n = s.length();

        int[] arr = new int[27];
        for (int i = 0; i < n; i++) {
            arr[s.charAt(i) - 'a']++;
        }

        int oddOccurences = 0, sumCharsOfOdd = 0;

        for (int i = 0; i < n; i++) {
            if (arr[s.charAt(i) - 'a'] % 2 != 0) {
                oddOccurences++;
                sumCharsOfOdd += arr[s.charAt(i) - 'a'];
            }
        }

        if (oddOccurences <= 1) {
            bw.write("First\n");
            bw.close();
            return;
        }

        if (sumCharsOfOdd % 2 == 0) {
            bw.write("Second\n");
        } else {
            bw.write("First\n");
        }
        

        br.close();
        bw.close();
    }
}