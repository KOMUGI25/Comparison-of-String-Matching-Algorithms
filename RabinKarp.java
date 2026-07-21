public class RabinKarp {

    static final int d = 256;
    static final int q = 101;

    public static int search(String text, String pattern) {

        int n = text.length();
        int m = pattern.length();

        int p = 0;
        int t = 0;
        int h = 1;

        int matches = 0;

        for (int i = 0; i < m - 1; i++)
            h = (h * d) % q;

        for (int i = 0; i < m; i++) {
            p = (d * p + pattern.charAt(i)) % q;
            t = (d * t + text.charAt(i)) % q;
        }

        for (int i = 0; i <= n - m; i++) {

            if (p == t) {

                int j;

                for (j = 0; j < m; j++) {

                    if (text.charAt(i + j) != pattern.charAt(j))
                        break;
                }

                if (j == m)
                    matches++;
            }

            if (i < n - m) {

                t = (d * (t - text.charAt(i) * h)
                        + text.charAt(i + m)) % q;

                if (t < 0)
                    t += q;
            }
        }

        return matches;
    }

    public static int getQ() {
        return q;
    }
}