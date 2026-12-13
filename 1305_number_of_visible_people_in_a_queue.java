class Solution {
     
    public int[] canSeePersonsCount(int[] heights) {
        Stack<Integer> s = new Stack<>();
        int res[] = new int[heights.length];
        for(int i=heights.length-1;i>=0;i--){ //10,6,8,5,11,9
            while(!s.isEmpty() && heights[s.peek()]<heights[i]){
                res[i]=res[i]+1;
                s.pop();
            }
            if(!s.isEmpty())
            res[i]=res[i]+1;
            s.push(i);
        }
        return res;
    }
}