class Solution {
    public boolean isAnagram(String s, String t) {
        /*approach:
        * have 2 hashmaps of int,str's
        * add each character and number of appearances to correlating hashmap
        * if hashmaps are equal at the end, reutrn true
        */
        if(s.length() != t.length()){
            return false;
        }
        HashMap<Character, Integer> mapS = new HashMap<>();
        HashMap<Character, Integer> mapT = new HashMap<>();
        for(int i = 0; i<s.length(); i++){
            if(mapS.containsKey(s.charAt(i))){
                mapS.put(s.charAt(i), mapS.get(s.charAt(i))+1);
            }
            else{
                mapS.put(s.charAt(i), 1);
            }
            if(mapT.containsKey(t.charAt(i))){
                mapT.put(t.charAt(i), mapT.get(t.charAt(i))+1);
            }
            else{
                mapT.put(t.charAt(i), 1);
            }
        }
        return mapS.equals(mapT);
    }
}
