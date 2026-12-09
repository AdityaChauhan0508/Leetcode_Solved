class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();

        boolean[][] map = new boolean[128][128];

        for(char[] mapp : mappings){
            char oldChar = mapp[0];
            char newChar = mapp[1];

            map[newChar][oldChar] = true;
        }

        for(int i = 0; i <= n - m; i++){
            boolean match = true;

            for(int j = 0; j < m; j++){
                char a = s.charAt(i + j);
                char b = sub.charAt(j);

                if(a != b && !map[a][b]){
                    match = false;
                    break;
                }
            }

            if(match){
                return true;
            }
        }

        return false;
    }
}