class Solution {
    public boolean isAnagram(String s, String t) {

        //check the length of s and t
        if(s.length() != t.length()){
            return false;
        }

        int[] count = new int[26];

        //increase the value of string s
        for(char c : s.toCharArray()){
            count[c - 'a']++;
        }

        //decrease the value of string t
        for(char c : t.toCharArray()){
            count[c - 'a']--;
        }

        //check all values 
        for(int value : count){
            if(value != 0){
                return false;
            }
        }

        return true;

    }
}
