import java.io.*;
import java.util.*;
 
public class Main {
 
    public static void main(String[] args) throws IOException {
 
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );
 
        String firstLine = br.readLine();
 
        // Handle empty input
        if (firstLine == null || firstLine.trim().isEmpty()) {
            return;
        }
 
        int t = Integer.parseInt(firstLine.trim());
 
        while (t-- > 0) {
 
            StringTokenizer st = new StringTokenizer(br.readLine());
 
            int n = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
 
            int[] a = new int[n];
 
            st = new StringTokenizer(br.readLine());
 
            for (int i = 0; i < n; i++) {
                a[i] = Integer.parseInt(st.nextToken());
            }
 
            int m = n - k + 1;
 
            int[] pref = new int[n];
 
            for (int i = 0; i < n - 1; i++) {
 
                pref[i + 1] = pref[i];
 
                if (a[i] != a[i + 1]) {
                    pref[i + 1]++;
                }
            }
 
            int ans = 0;
 
            for (int i = 0; i < k; i++) {
 
                int unequal = pref[i + m - 1] - pref[i];
 
                if (unequal == 0) {
                    ans++;
                }
            }
 
            System.out.println(ans);
        }
 
        br.close();
    }
}
