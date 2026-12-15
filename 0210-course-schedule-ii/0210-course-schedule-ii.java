class Solution {
    int[] ans ; 
    public int[] findOrder(int n, int[][] graph) {
        // Kahns algorithm for topological sort
        ans = new int[n];
        int[] inDegree = new int[n];
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for(int i = 0; i< n; i++){
            adj.put(i, new ArrayList<>());
        }
        for(int i =0; i< graph.length; i++){
            adj.get(graph[i][1]).add(graph[i][0]);
            inDegree[graph[i][0]]++; 
        }
        Deque<Integer> queue = new ArrayDeque<>();
        // put the nodes with ingree 0 in queue
        // this loop helps in case of disconnected graph 
        for (int i = 0; i< n;i++){
            if(inDegree[i] == 0 ){
                queue.add(i); 
            }
        }
        int count =0 ;
        int i = 0; 
        while(!queue.isEmpty()){
            int temp = queue.poll();
            count++; 
            ans[i] = temp; 
            i++; 
            for(int val : adj.getOrDefault(temp, new ArrayList<>())){
                inDegree[val]--; 
                if(inDegree[val] ==0 ){
                    queue.add(val);
                }
            }
        }
        if(count == n){
            return ans; 
        }
        return new int[]{}; 
    }
}