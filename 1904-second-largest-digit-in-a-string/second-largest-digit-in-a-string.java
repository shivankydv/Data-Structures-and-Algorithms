class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secLargest = -1;
        for(char c : s.toCharArray()){
            if(!Character.isDigit(c)){
                continue;
            }
            int num = c-'0';
            if(num >largest){
                secLargest = largest;
                largest = num;
            }
            else if(num<largest && num>secLargest){
                secLargest = num;
            }
            
        }
        return secLargest;
    }
}