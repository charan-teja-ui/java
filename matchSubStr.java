
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] allowed = new boolean[128][128];

        for (int i = 0; i < 128; i++) {
            allowed[i][i] = true;
        }

        for (int i = 0; i < mappings.length; i++) {
            allowed[mappings[i][0]][mappings[i][1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            int j;

            for (j = 0; j < m; j++) {
                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (!allowed[a][b]) {
                    break;
                }
            }

            if (j == m) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Solution obj = new Solution();

        String s = "fool3e7bar";
        String sub = "leet";

        char[][] mappings = {
            {'e', '3'},
            {'t', '7'},
            {'t', '8'}
        };

        System.out.println(obj.matchReplacement(s, sub, mappings));
    }
}
