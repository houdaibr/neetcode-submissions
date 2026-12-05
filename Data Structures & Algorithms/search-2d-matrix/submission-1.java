class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m= matrix.length;
                int n=matrix[0].length;
        int left=0;
        int right=n-1;
        int i=0;
        while(i<m){
                while(left<=right){
                    int mid=(left+right)/2;
                    if(target==matrix[i][mid]){
                        return true;
                    } else if(matrix[i][mid]>target){
                        right=mid-1;
                    }else if(matrix[i][mid]<target){
                        left=mid+1;
                       
                    }}
                        i++;
                        left=0;
                        right=n-1;

                     
                }
            
            return false;
        }
    }

