/**
 * Problem: Flipping an Image (https://leetcode.com/problems/flipping-an-image/)
 * Approach: In place, for each row: reverse it with two pointers, then invert every bit. The
 *           commented-out method is an earlier version that wrote into a new matrix.
 * Time: O(n^2)  Space: O(1)
 */
class Solution {
    // public int[][] flipAndInvertImage(int[][] image) {
    //     int [][] result = new int[image.length][image.length];
    //     for(int i=0;i<image.length;i++){
    //         for(int j=0;j<image.length;j++){
    //             result[i][j]=image[i][image.length-1-j];
    //             result[i][j] = result[i][j] == 0 ? 1 : 0;
    //         }
    //     }
    //     return result;
    // }
    public int[][] flipAndInvertImage(int[][] image) {
        for(int i=0;i<image.length;i++){
            int j = 0;
            int k = image.length-1;
            while(j<k){
                int temp = image[i][j];
                image[i][j] = image[i][k];
                image[i][k] = temp;
                j++;
                k--; 
            }
            for(j=0;j<image[i].length;j++){
                image[i][j] = image[i][j] == 0 ? 1 : 0;
            }
        }
        return image;
    }
}