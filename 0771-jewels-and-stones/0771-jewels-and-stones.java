class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int var[] = new int[52];
        for(int i=0;i<jewels.length();i++){
            char ch = jewels.charAt(i);
            if(!Character.isUpperCase(ch)){
                var[ch - 'a']++;
            }
            else{
                var[ch - 'A' + 26]++;
            }
        }
        int count=0;
        for(int i=0; i<stones.length();i++){
            char ch = stones.charAt(i);
            if(Character.isUpperCase(ch)){
                if(var[ch - 'A' + 26] != 0){
                    count++;
                }
            }
            else{
                if(var[ch - 'a'] != 0){
                    count++;
                }
            }
        }
        return count;
    }
}