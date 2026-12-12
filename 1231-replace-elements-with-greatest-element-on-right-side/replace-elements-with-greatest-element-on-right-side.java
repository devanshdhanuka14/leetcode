class Solution {
    public int[] replaceElements(int[] arr) {
        int max = arr[arr.length-1];
        arr[arr.length-1]=-1;
        if(arr.length==1){
            arr[0]=-1;
            return arr;
        }

        for(int i = arr.length-2; i>=0; i--){
            int temp = 0;
            if(arr[i]>max){
                temp=max;
                max=arr[i];
                arr[i]=temp;
            }
            else{
                arr[i]=max;
            }
        }
        return arr;
    }
}