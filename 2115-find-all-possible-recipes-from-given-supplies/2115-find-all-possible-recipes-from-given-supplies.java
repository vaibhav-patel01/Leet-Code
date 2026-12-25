class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ig, String[] supplies) {
        // Set<String> set= new HashSet<>(); 
        // List<String> list = new ArrayList<>(); 
        // for(String s : supplies){
        //     set.add(s); 
        // }
        // boolean hasAll = true; 
        // while(hasAll){
        //     hasAll = false ; 
        //     for(int i = 0; i < recipes.length; i++){
        //         if(!set.contains(recipes[i]) && set.containsAll(ig.get(i))){
        //             set.add(recipes[i]); 
        //             list.add(recipes[i]); 
        //             hasAll = true; 
        //         }
        //     }
        // }
        // return list; 

        // topological sort; 
        List<String> list = new ArrayList<>();
        Map<String , Integer> indegree = new HashMap<>(); 
        Map<String, List<String> > adj = new HashMap<>(); 
        Deque<String> queue = new ArrayDeque<>(); 
        for(int i = 0; i < recipes.length; i++){
            indegree.put(recipes[i], ig.get(i).size());
            for(String s : ig.get(i)){
                adj.computeIfAbsent(s, k -> new ArrayList<>()).add(recipes[i]);
            }
        }
        for(String s: supplies){
            queue.offer(s); 
        }

        while(!queue.isEmpty()){
            String temp = queue.poll();
            for(String recipe : adj.getOrDefault(temp, new ArrayList<>())){
                indegree.put(recipe, indegree.get(recipe) -1);
                if(indegree.get(recipe) == 0){
                    list.add(recipe); 
                    queue.offer(recipe); 

                }
            }
        }
        return list; 
    }
}