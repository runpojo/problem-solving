import java.util.*;

class Solution {
    public int solution(int[][] data, int col, int row_begin, int row_end) {
        
        Arrays.sort(data, (o1, o2) -> {
            int index = col - 1;
            if (o1[index] != o2[index]) {
                return o1[index] - o2[index];
            }
            return o2[0] - o1[0];
        });
        
        int[] s = new int[row_end - row_begin + 1];
        for (int i = row_begin; i < row_end + 1; i++) {
            for (int j = 0; j < data[i - 1].length; j++) {
                s[i - row_begin] += data[i - 1][j] % i;
            }
        }
        
        int answer = s[0];
        for (int i = 1; i < row_end - row_begin + 1; i++) {
            answer = answer ^ s[i];
        }
        
        return answer;
    }
}