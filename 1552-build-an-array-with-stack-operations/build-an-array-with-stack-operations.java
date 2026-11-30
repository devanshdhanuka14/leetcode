class Solution {
    public List<String> buildArray(int[] target, int n) {
        Deque<Integer> stack = new ArrayDeque<>();
        int j = 0;
        List<String> list = new ArrayList<>();
        
        for(int i = 1; i<=n; i++){
            stack.offer(i);
            list.add("Push");
            if(i==target[j]){
                j++;
            }
            else{
                stack.poll();
                list.add("Pop");
            }
            if(j==target.length){
                break;
            }
        }
        return list;
    }
}