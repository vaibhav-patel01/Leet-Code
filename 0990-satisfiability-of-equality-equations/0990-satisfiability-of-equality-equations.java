class Solution {
    private int[] parent; 
    private int[] rank ;
    public boolean equationsPossible(String[] equations) {
        parent = new int[26]; 
        rank = new int[26]; 
        for (int i = 0; i < 26; i++) parent[i] = i;

        for (String s : equations) {
            if (s.charAt(1) == '=') {
                union(s.charAt(0) - 'a', s.charAt(3) - 'a');
            }
        }
        for (String s : equations) {
            if (s.charAt(1) == '!') {
                if (find(s.charAt(0) - 'a') == find(s.charAt(3) - 'a')) {
                    return false;
                }
            }
        }
        return true;
    }
    private int find(int a){
        if(parent[a] == a){
            return a; 
        }
        return parent[a] = find(parent[a]);
    }
    private void union(int x, int y){
        int x_parent = find(y);
        int y_parent = find(x);
        if(x_parent == y_parent){
            return ;
        }
        if(rank[x_parent] > rank[y_parent]){
            parent[y_parent] = x_parent;
        }
        else if(rank[x_parent] < rank[y_parent]){
            parent[x_parent] = y_parent;
        }
        else{
            parent[x_parent] = y_parent;
            rank[y_parent]++; 
        }

    }

}