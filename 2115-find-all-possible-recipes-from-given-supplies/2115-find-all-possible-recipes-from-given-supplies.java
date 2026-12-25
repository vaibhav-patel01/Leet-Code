class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ig, String[] supplies) {
        Set<String> set= new HashSet<>(); 
        List<String> list = new ArrayList<>(); 
        for(String s : supplies){
            set.add(s); 
        }
        boolean hasAll = true; 
        while(hasAll){
            hasAll = false ; 
            for(int i = 0; i < recipes.length; i++){
                if(!set.contains(recipes[i]) && set.containsAll(ig.get(i))){
                    set.add(recipes[i]); 
                    list.add(recipes[i]); 
                    hasAll = true; 
                }
            }
        }
        return list; 
    }
}