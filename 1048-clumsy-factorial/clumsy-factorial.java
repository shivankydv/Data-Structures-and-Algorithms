class Solution {
    public int clumsy(int n) {
        Stack<Integer> st = new Stack<>();
        st.push(n);
        int num = n-1;
        int op = 0;
        while(num>0){
            if(op%4==0){
                st.push(st.pop()*num);
            }
            else if(op%4==1){
                st.push(st.pop()/num);
            }
            else if(op%4==2){
                st.push(num);
            }
            else{
                st.push(-num);
            }
            num--;
            op++;
        }
        int ans = 0;
        while(!st.isEmpty()){
            ans += st.pop();
        }
        return ans;
    }
}