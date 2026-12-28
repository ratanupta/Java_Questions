package Arrays.TwoPointersQuestions;

public class TrappingWater {

    public static void main(String[] args) {
        int[] height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        TrappingWater trappingWater = new TrappingWater();
        System.out.println(trappingWater.trap(height));
    }

    public int trap(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int leftMaximumBoundary = 0;
        int rightMaximumBoundary = 0;
        int waterTrapped = 0;

        while(left < right){
            if(height[left] < height[right]){
                leftMaximumBoundary = Math.max(leftMaximumBoundary, height[left]);
                waterTrapped = waterTrapped + leftMaximumBoundary - height[left];
                left++;
            }
            else {
                rightMaximumBoundary = Math.max(rightMaximumBoundary, height[right]);
                waterTrapped = waterTrapped + rightMaximumBoundary - height[right];
                right--;
            }
        }
        return waterTrapped;
    }
}
/*

   if(height[left] < height[right]){
                leftMaximumBoundary = Math.max(leftMaximumBoundary , height[left]); // left mamximum boundary
                waterTrapped = waterTrapped + leftMaximumBoundary - height[left];
                left++;
            }
            else {
                rightMaximumBoundary = Math.max(rightMaximumBoundary ,height[right]); // right maximum boundary
                waterTrapped = waterTrapped + rightMaximumBoundary - height[right];
                right--;
            }
Ab socho:
- Jahan building sabse chhoti hai aur dono taraf tall buildings hain, wahan paani ruk sakta hai.
- Agar left ya right side par boundary hi nahi hai, toh paani bahar nikal jayega.
- Paani utna hi rukega jitni height tak dono sides support kar sakti hain.
Logic:
1. Left side ki maximum boundary find karo (leftMax).
2.. Right side ki maximum boundary find karo (rightMax).
3. Dono mein se minimum boundary nikalo
4. Us minimum boundary mein se current building ki height minus kar do.
Formula:
\[
Water[i] = \min(leftMax,rightMax)-height[i]
\]
 */