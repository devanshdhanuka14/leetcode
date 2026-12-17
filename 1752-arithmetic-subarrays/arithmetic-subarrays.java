class Solution {
    public List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) {
        List<Boolean> list = new ArrayList<>();
        int m = l.length;

        for(int i = 0; i<m; i++){
            int[] arr = Arrays.copyOfRange(nums,l[i],r[i]+1);
            Arrays.sort(arr);

            int flag = 1;
            for(int j = 0; j<arr.length; j++){
                if(j+2<arr.length && (arr[j+1]-arr[j])!=(arr[j+2]-arr[j+1])){
                    flag = 0;
                    break;
                }
            }
            if(flag==1){
                list.add(true);
            }
            else{
                list.add(false);
            }
        }
        return list;
    }
}