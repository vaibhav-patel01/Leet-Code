class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        Map<Integer, List<int[]>> adj = new HashMap<>(); 
        Queue<int[]> queue = new ArrayDeque<>();
        int[] arr = new int[n]; 
        Arrays.fill(arr,Integer.MAX_VALUE);
        for(int i = 0; i < n; i++){
            adj.put(i, new ArrayList<>() ); 
        }
        for(int i = 0; i < flights.length; i++){
            adj.get(flights[i][0]).add(new int[]{flights[i][2],flights[i][1]}); 
        }
        queue.offer(new int[]{0,src}); 
        arr[src] = 0; 
        int level = 0; 
        while(!queue.isEmpty() && level <= k){
            int size = queue.size(); 
            for (int j = 0; j < size; j++){
                int[] temp = queue.poll(); 
                int u = temp[1];
                int d = temp[0];
                for(int[] pair : adj.get(u)){
                    int w= pair[0];
                    int v = pair[1];
                    if(d+w < arr[v]){
                        arr[v] = d+w; 
                        queue.offer(new int[] {d+w, v});
                    }
                }
            }
            level++;
            
        }
        if(arr[dst] != Integer.MAX_VALUE){
            return arr[dst]; 
        }
        return -1; 
    }
}