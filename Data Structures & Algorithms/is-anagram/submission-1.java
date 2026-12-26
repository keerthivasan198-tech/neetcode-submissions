class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        boolean anagram=true;
        char word[]=s.toCharArray();
        char word1[]=t.toCharArray();
        Arrays.sort(word);
        Arrays.sort(word1);
        for(int i=0;i<s.length();i++){
            if(word[i]!=word1[i]){
                anagram=false;

                }
        }

    return anagram;
        
        

    
}
}
