import java.util.*;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (List<Integer> p : pairs) {
            int a = p.get(0), b = p.get(1);
            adj.get(a).add(b);
            adj.get(b).add(a);
        }

        boolean[] visited = new boolean[n];
        char[] res = s.toCharArray();

        for (int i = 0; i < n; i++) {
            if (visited[i]) continue;
            List<Integer> idxs = new ArrayList<>();
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(i);
            visited[i] = true;

            while (!stack.isEmpty()) {
                int node = stack.pop();
                idxs.add(node);
                for (int nei : adj.get(node)) {
                    if (!visited[nei]) {
                        visited[nei] = true;
                        stack.push(nei);
                    }
                }
            }
            Collections.sort(idxs);
            char[] chars = new char[idxs.size()];
            for (int j = 0; j < idxs.size(); j++) {
                chars[j] = s.charAt(idxs.get(j));
            }
            Arrays.sort(chars);
            for (int j = 0; j < idxs.size(); j++) {
                res[idxs.get(j)] = chars[j];
            }
        }
        return new String(res);
    }
}