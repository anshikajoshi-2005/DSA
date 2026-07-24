import java.util.*;
class LC_496 {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int N=nums2.length;
        int []right=new int[N];

        Stack<Integer> stk=new Stack<>();

        for (int i = N - 1; i >= 0; i--){
            while(!stk.isEmpty() && nums2[stk.peek()]<=nums2[i]){
                stk.pop();
            }
            if(stk.isEmpty()){
                right[i]=-1;
            }
            else{
                right[i]=nums2[stk.peek()];
            }
            stk.push(i);
        }
        //map with nums1
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int i=0;i<N;i++){
            map.put(nums2[i],right[i]);
        }

        int[] ans=new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
           ans[i]=map.get(nums1[i]);
        }
        return ans;
    }
}