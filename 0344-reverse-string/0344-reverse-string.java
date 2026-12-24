class Solution {
    public void reverseString(char[] s) {
        int n = s.length;
        char[] copy = s.clone();
        for(int i = 0; i < n; i++){
            s[i] = copy[n - i - 1];
        }
        
    }
}