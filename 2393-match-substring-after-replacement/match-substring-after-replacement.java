class Solution {
        public boolean matchReplacement(String s, String sub, char[][] mappings) {
                int n = s.length();
                        int m = sub.length();
                                if (m > n) {
                                            return false;
                                                    }

                                                            boolean[][] allowed = new boolean[128][128];
                                                                    for (char[] map : mappings) {
                                                                                allowed[map[0]][map[1]] = true;
                                                                                        }

                                                                                                for (int start = 0; start <= n - m; start++) {
                                                                                                            boolean matches = true;
                                                                                                                        for (int j = 0; j < m; j++) {
                                                                                                                                        char from = sub.charAt(j);
                                                                                                                                                        char to = s.charAt(start + j);
                                                                                                                                                                        if (from != to && !allowed[from][to]) {
                                                                                                                                                                                            matches = false;
                                                                                                                                                                                                                break;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                        if (matches) {
                                                                                                                                                                                                                                                                        return true;
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                            }

                                                                                                                                                                                                                                                                                                    return false;
                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                        }
