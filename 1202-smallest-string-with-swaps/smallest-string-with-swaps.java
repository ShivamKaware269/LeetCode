class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        
        // 1. Build the adjacency list for the undirected graph
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (List<Integer> pair : pairs) {
            int u = pair.get(0);
            int v = pair.get(1);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        char[] result = new char[n];
        boolean[] visited = new boolean[n];

        // 2. Find every connected component using DFS
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                List<Integer> indices = new ArrayList<>();
                List<Character> chars = new ArrayList<>();
                
                dfs(i, s, adj, visited, indices, chars);

                // 3. Sort both lists so smallest chars go to earliest indices
                Collections.sort(indices);
                Collections.sort(chars);

                for (int k = 0; k < indices.size(); k++) {
                    result[indices.get(k)] = chars.get(k);
                }
            }
        }

        return new String(result);
    }

    private void dfs(int node, String s, List<List<Integer>> adj, boolean[] visited,
                     List<Integer> indices, List<Character> chars) {
        visited[node] = true;
        indices.add(node);
        chars.add(s.charAt(node));

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, s, adj, visited, indices, chars);
            }
        }
    }
}
