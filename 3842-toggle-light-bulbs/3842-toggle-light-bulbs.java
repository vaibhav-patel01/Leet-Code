class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>(); 
        int[] freq = new int[101]; 
        for(int val : bulbs){
            freq[val]++; 
        }
        for(int i = 0; i < 101;i++){
            if(freq[i] % 2 == 1){
                list.add(i);
            }
        }
        return list; 
    }
}