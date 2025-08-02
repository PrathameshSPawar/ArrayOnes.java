https://leetcode.com/problems/trapping-rain-water/
//Approach 1st
class Solution {
    public int trap(int[] height) {
        int leftM=0,rightM=0,total=0,n=height.length;
        int left=0,right=n-1;
        while(left<right) {
            if(height[left]<=height[right]) {
                if(leftM>height[left]) {
                    total+=leftM-height[left];
                } else {
                    leftM=height[left];
                }
                left++;
            } else {
                if(rightM>height[right]) {
                    total+=rightM-height[right];
                } else {
                    rightM=height[right];
                }
                right--;
            }
        }
        return total;
    }
}


//Approach 2nd
class Solution {
    public int trap(int[] height) {
        int leftMax=0,n=height.length;
        int rightMax[]=new int[n];
        rightMax[n-1]=height[n-1];
        for(int i=n-2;i>=0;i--) {
            if(height[i]>rightMax[i+1]) {
                rightMax[i]=height[i];
            } else {
                rightMax[i]=rightMax[i+1];
            }
        }

        int total=0;
        for(int ind=0;ind<n;ind++) {
            leftMax=Math.max(leftMax,height[ind]);
            if(leftMax>height[ind] && rightMax[ind]>height[ind]) {
                total+=Math.min(leftMax,rightMax[ind])-height[ind];
            }
        }
        return total;
    }
}
