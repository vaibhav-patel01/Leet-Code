class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        int[] ans = new int[n+1]; 
        Arrays.fill(ans, 100000);
        int len = times.length; 
        List<List<int[]>> adj = new ArrayList<>(); 
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a,b) -> (a[0] == b[0]) ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0])
        );
        for (int i = 0; i <= n; i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0; i <len ; i++){
            adj.get(times[i][0]).add(new int[]{times[i][2], times[i][1]});
        }
        minHeap.offer(new int[]{0, k});
        ans[k]= 0; 
        while(!minHeap.isEmpty()){
            int[] temp = minHeap.poll(); 
            int dist = temp[0]; 
            int u = temp[1]; 
            if (dist > ans[u]) continue;   // remove outdated entry
            for(int[] entry : adj.get(u) ){
                int d = entry[0]; 
                int v = entry[1]; 
                if(dist+ d < ans[v]){
                    ans[v] = dist+ d ; 
                    minHeap.offer(new int[] {dist+ d, v});
                } 
            }
        }
        int max = 0; 
        for(int i  = 1; i < ans.length ;i++){
            max = Math.max(ans[i], max); 
        }
        return (max == 100000)? -1 : max;  

    }
}