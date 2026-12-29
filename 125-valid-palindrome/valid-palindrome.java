class Solution {
    public boolean isPalindrome(String s) {
        return check(s, 0, s.length()-1);
    }
    static boolean check(String s, int left, int right){
        if(left>=right) return true;
        if(!Character.isLetterOrDigit(s.charAt(left))) return check(s, left+1, right);
        if(!Character.isLetterOrDigit(s.charAt(right))) return check(s, left, right-1);
        char l = Character.toLowerCase(s.charAt(left));
        char r = Character.toLowerCase(s.charAt(right));
        if(l!=r) return false;
        return check(s, left+1, right-1);
    }
}