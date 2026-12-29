//TOOK HELP
class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;

        int[] leftSmaller = new int[n];
        int[] rightSmaller = new int[n];
        Arrays.fill(leftSmaller, -1);     // no shorter bar on the left  → wall at -1
        Arrays.fill(rightSmaller, n);     // no shorter bar on the right → wall at n

        Deque<Integer> stack = new ArrayDeque<>();   // stores INDICES

        // Pass 1: first shorter bar on the RIGHT (scan left → right)
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && heights[i] < heights[stack.peek()]) {
                rightSmaller[stack.pop()] = i;
            }
            stack.push(i);
        }

        stack.clear();   // reuse the same stack for pass 2

        // Pass 2: first shorter bar on the LEFT (scan right → left)
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && heights[i] < heights[stack.peek()]) {
                leftSmaller[stack.pop()] = i;
            }
            stack.push(i);
        }

        // Pass 3: each bar as the shortest bar of its rectangle
        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            int width = rightSmaller[i] - leftSmaller[i] - 1;
            int area = heights[i] * width;
            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }
}