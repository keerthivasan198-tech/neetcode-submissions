class Solution {
    public void reverseString(char[] s) {
        int start=0;
        int j=s.length-1;
        while(start<j){
        
            char temp=s[j];
            s[j]=s[start];
            s[start]=temp;
            start++;
            j--;
        }
        System.out.println(s);
    }
        
        
}