class Solution {
    private int[] parent; 
    private int[] rank; 
    public long countPairs(int n, int[][] edges) {
        parent = new int[n];
        rank = new int[n];
        Map<Integer, Integer> map = new HashMap<>(); 
        for(int i = 0; i< n; i++){
            parent[i] = i; 
        } 
        for(int i = 0; i < edges.length; i++){
            union(edges[i][0], edges[i][1]);
        }
        for(int i = 0; i < n ;i++){
            map.put(find(i), map.getOrDefault(find(i), 0)+1);
        }
        long remaining = n; 
        long ans = 0; 
        for(int val : map.values()){
            ans += val * (remaining - val);
            remaining = remaining - val; 
        }
        return ans;
    }
    private int find(int i){
        if(parent[i] == i){
            return i;
        }
        return parent[i] = find(parent[i]); 
    }
    private void union(int a, int b){
        int b_parent = find(b); 
        int a_parent = find(a); 
        if(b_parent == a_parent){
            return ; 
        }
        if(rank[a_parent] > rank[b_parent]){
            parent[b_parent] = a_parent ; 
        }
        else if(rank[a_parent] < rank[b_parent]){
            parent[a_parent ] = b_parent ; 
        }
        else{
            parent[a_parent ] = b_parent ; 
            rank[b_parent]++; 
        }
        return ;
    }
}