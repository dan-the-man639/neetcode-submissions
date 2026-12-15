class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        return boo(0, matrix.length-1, matrix.length/2,matrix, target);
    }


    public boolean boo (int left, int right, int oldMid, int[][] matrix, int target){
        if (left > right) return false;

        if(target < matrix[oldMid][0]){
            int newMid = (right - left) / 2;

            return boo(left, oldMid - 1, newMid, matrix, target);
        }

        else if(target > matrix[oldMid][ (matrix[oldMid].length - 1) ]){
            int newMid = left + (right - left) / 2;

            return boo(oldMid + 1, right, newMid, matrix, target);
        }

        else {
            for ( int i : matrix[oldMid]){
                if(i == target) return true;
            }

            return false;
        }


    }

}


//each row is a node 
// each square in each row would be it's own sub tree in the node



// middle of row
    // if target is smaller than first & last of the row -> go left
    // if target is bigger than the first and last of row -> go right
    // else search the current row
        //if exist -> true
        //if no exist -> false
    

