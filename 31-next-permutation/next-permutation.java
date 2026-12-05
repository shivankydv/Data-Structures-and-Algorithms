class Solution {
    public void nextPermutation(int[] arr) {
        int point = -1;
        for(int i=arr.length-1;i>0;i--){
            if(arr[i]>arr[i-1]){
                point = i-1;
                break;
            }
        }
        if(point==-1){
            reverse(arr, 0, arr.length-1);
        }
        else{
            for(int i=arr.length-1;i>=0;i--){
                if(arr[i] > arr[point]){
                    swap(arr, i, point);
                    break;
                }
            }
            reverse(arr, point+1, arr.length-1);
        }
    }
    public static void reverse(int[] arr, int i, int j){
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }
    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}