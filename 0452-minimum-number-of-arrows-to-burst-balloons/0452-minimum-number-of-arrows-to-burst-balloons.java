class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]); // Sort by 1st position
            }
            return Integer.compare(a[1], b[1]);     // Tie-breaker: sort by 2nd position
        });

        int n=points.length;
        int i=0;
        int arrowCount=0;
        while (i<n){
            int end=points[i][1];
            i++;
            while (i<n && points[i][0]<=end){
                end = Math.min(end, points[i][1]);
                i++;
                
            }
            arrowCount++;
        }

        return arrowCount;
    }
}