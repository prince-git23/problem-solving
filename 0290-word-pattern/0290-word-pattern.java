class Solution {
    public boolean wordPattern(String pattern, String s) {
        String words[] = s.split(" ");
        HashMap<Character,String> map = new HashMap<>();
        HashSet<String> used = new HashSet<>();
        if(pattern.length() != words.length) {
            return false;
        }
        for(int i =0;i<pattern.length();i++){
            char curr = pattern.charAt(i);
            if(map.containsKey(curr)){
                if(!map.get(curr).equals(words[i]))
                    return false;
            }
            else{
                if(used.contains(words[i])) 
                    return false;
                map.put(curr,words[i]);
                used.add(words[i]);
            }
        }
        return true;
    }
}