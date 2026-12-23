package Arrays.TwoPointersQuestions;
/*
Input:
height = [1,8,6,2,5,4,8,3,7]
Output:
49
 */
public class ContainerWithMostWater {
    public static void main(String[] args){
        int[] height = {1,8,6,2,5,4,8,3,7};
        ContainerWithMostWater obj = new ContainerWithMostWater();
        int maxArea = obj.findMostWaterInContainer(height);
        System.out.print("Max contain water : " + maxArea);
    }

    public int findMostWaterInContainer(int[] height){
       int leftPointer = 0;
       int rightPointer =  height.length - 1;
       int maxWater = 0;
       int area = 0;
       int minheight = 0;
       int width = 0;
       while(leftPointer < rightPointer){
           width = rightPointer - leftPointer ;
           minheight = Math.min(height[leftPointer],height[rightPointer]);
           area = width*minheight;
           maxWater = Math.max(area, maxWater);
           if(height[leftPointer] < height[rightPointer]){
               leftPointer++;
           }
           else{
               rightPointer--;
           }
       }
       return maxWater;
    }

}
