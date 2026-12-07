class Solution {
    public int longestPalindrome(String s) {
        Map<Character,Integer> map = new HashMap<>();
        for(char ch : s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int sum=0;
        boolean odd = false;
        // We want to have largest even portion and drop the rest
        for(int freq : map.values()){
            sum+= (freq / 2 ) * 2;
            //for atleast 1 to be odd 
            if(freq % 2 == 1){
                odd = true;
            }
        }
        if(odd) return sum+1;
        return sum;
    }
}