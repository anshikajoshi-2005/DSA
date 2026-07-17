import java.util.*;
class LC_84 {
    public int largestRectangleArea(int[] heights) {
        int N = heights.length;
        int[] left=new int[N];
        int[] right=new int[N];

        Stack<Integer> stk1=new Stack<>();

        for(int i=0;i<N;i++) {
            while(!stk1.isEmpty() && heights[stk1.peek()] >= heights[i]) {
                stk1.pop();
            }
            if(stk1.isEmpty())
                left[i]=-1;
            else
                left[i]=stk1.peek();
        
            stk1.push(i);
        }

        Stack<Integer> stk2=new Stack<>();

        for(int i=N-1;i>=0;i--) {
            while(!stk2.isEmpty() && heights[stk2.peek()] >= heights[i]) {
                stk2.pop();
            }
            if(stk2.isEmpty())
                right[i]=-1;
            else
                right[i]=stk2.peek();
        
            stk2.push(i);
        }

        //Find max area
        int ans=0;
        for(int i=0;i<N;i++){
            int j=left[i];
            int k=right[i];

            if(k==-1)
              k=N;
            
            ans=Math.max(ans,heights[i]*(k-j-1));
        }
        return ans;
    }
}