import java.util.*;

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        int[][] arr = matrix;
        List<Integer> res = new ArrayList<>();

        int m = arr.length;
        int n = arr[0].length;

        char dir = 'r';
        int rows = 0;
        int cols = -1;

        int top = 0, bottom = m - 1;
        int left = 0, right = n - 1;

        for (int i = 0; i < m * n; i++) {

            switch (dir) {

                case 'r': {
                    cols++;
                    res.add(arr[rows][cols]);

                    if (cols == right) {
                        dir = 'd';
                        top++;
                    }
                }
                break;

                case 'd': {
                    rows++;
                    res.add(arr[rows][cols]);

                    if (rows == bottom) {
                        dir = 'l';
                        right--;
                    }
                }
                break;

                case 'l': {
                    cols--;
                    res.add(arr[rows][cols]);

                    if (cols == left) {
                        dir = 'u';
                        bottom--;
                    }
                }
                break;

                case 'u': {
                    rows--;
                    res.add(arr[rows][cols]);

                    if (rows == top) {
                        dir = 'r';
                        left++;
                    }
                }
                break;
            }
        }

        return res;
    }
}