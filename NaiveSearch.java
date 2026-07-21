public class NaiveSearch {

    public static int search(String text, String pattern) {

        int n = text.length();
        int m = pattern.length();

        int matches = 0;

        for (int i = 0; i <= n - m; i++) {

            int j;

            for (j = 0; j < m; j++) {
                if (text.charAt(i + j) != pattern.charAt(j))
                    break;
            }

            if (j == m) {
                matches++;
            }
        }

        return matches;
    }
}