class Solution {
    public int[] separateDigits(int[] nums) {
        ArrayList<Integer> arr = new ArrayList<>();

        for(int i = 0; i < nums.length; i++){
            int n = nums[i];
            int x = 0;
            int count = 0;

            int temp = n;
            while(temp > 0){
                count++;
                temp = temp / 10;
            }

            int[] digits = new int[count];

            for(int j = count-1; j >= 0; j--){
                x = n % 10;
                digits[j] = x;
                n = n / 10;
            }

            for(int j = 0; j < count; j++){
                arr.add(digits[j]);
            }
        }

        int[] array = new int[arr.size()];
        for(int i = 0; i < arr.size(); i++){
            array[i] = arr.get(i);
        }

        return array;
    }
}