import java.util.*;

class Solution {
    private Map<Integer, Deque<Integer>> adj = new HashMap<>();
        private List<int[]> path = new ArrayList<>();

            public int[][] validArrangement(int[][] pairs) {
                    Map<Integer, Integer> inDegree = new HashMap<>();
                            Map<Integer, Integer> outDegree = new HashMap<>();

                                    for (int[] pair : pairs) {
                                                int u = pair[0], v = pair[1];
                                                            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
                                                                        outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
                                                                                    inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
                                                                                            }

                                                                                                    int startNode = pairs[0][0];
                                                                                                            for (int node : outDegree.keySet()) {
                                                                                                                        if (outDegree.get(node) - inDegree.getOrDefault(node, 0) == 1) {
                                                                                                                                        startNode = node;
                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                            }

                                                                                                                                                                                    dfs(startNode);

                                                                                                                                                                                            Collections.reverse(path);
                                                                                                                                                                                                    return path.toArray(new int[pairs.length][2]);
                                                                                                                                                                                                        }

                                                                                                                                                                                                            private void dfs(int u) {
                                                                                                                                                                                                                    Deque<Integer> neighbors = adj.get(u);
                                                                                                                                                                                                                            while (neighbors != null && !neighbors.isEmpty()) {
                                                                                                                                                                                                                                        int v = neighbors.pollFirst();
                                                                                                                                                                                                                                                    dfs(v);
                                                                                                                                                                                                                                                                path.add(new int[]{u, v});
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                            