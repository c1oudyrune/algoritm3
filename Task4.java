import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Task4 {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] h = new int[m];
        int[] stack = new int[m + 1];
        long best = 0;

        for (int i = 0; i < n; i++) {
            String line = in.readLine().trim();
            for (int j = 0; j < m; j++) {
                if (line.charAt(j) == '1') {
                    h[j]++;
                } else {
                    h[j] = 0;
                }
            }

            int top = -1;
            for (int j = 0; j <= m; j++) {
                int cur = (j < m) ? h[j] : 0;
                while (top >= 0 && h[stack[top]] >= cur) {
                    int height = h[stack[top]];
                    top--;
                    int width = (top >= 0) ? j - stack[top] - 1 : j;
                    long area = (long) height * width;
                    if (area > best) {
                        best = area;
                    }
                }
                stack[++top] = j;
            }
        }

        System.out.println(best);
    }
}