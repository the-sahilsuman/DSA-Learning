class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<Integer> stack=new ArrayDeque<>();
        int maxArea=0;
        int n=heights.length;

        for (int i=0;i<=n;i++){
            int currHeight= (i==n)? 0: heights[i];
            while (!stack.isEmpty() && heights[stack.peek()]>=currHeight){
                int mid=stack.pop();
                int h=heights[mid];
                int w = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, h * w);
            }
            stack.push(i);
        }
        return maxArea;
    }
}