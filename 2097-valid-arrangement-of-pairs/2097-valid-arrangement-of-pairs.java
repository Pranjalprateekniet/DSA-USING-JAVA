class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, List<Integer>> graph = new HashMap<>();

        for(int[] edge: pairs) {
            int end = edge[1];
            inDegree.put(end, inDegree.getOrDefault(end, 0) + 1);
            graph.computeIfAbsent(edge[0], _ -> new ArrayList<>()).add(end);
        }

        Integer start = null;
        for(Map.Entry<Integer, List<Integer>> entry: graph.entrySet()) {
            int currNode = entry.getKey();
            int outDegree = entry.getValue().size();
            if(inDegree.getOrDefault(currNode, 0) < outDegree) {
                start = currNode;
                break;
            }
            if(start == null) { start = currNode; }
        }

        List<Integer> path = new ArrayList<>();
        dfs(graph, start, path);

        int[][] res = new int[path.size() - 1][2];
        for(int i = path.size() - 1, j = 0; i > 0; i--, j++) {
            res[j][0] = path.get(i);
            res[j][1] = path.get(i - 1);
        }

        return res;
    }

    private void dfs(Map<Integer, List<Integer>> graph, int start, List<Integer> path) {
        List<Integer> edges = graph.get(start);
        while(edges != null && !edges.isEmpty()) {
            int next = edges.remove(edges.size() - 1);
            dfs(graph, next, path);
        }
        path.add(start);
    }
}