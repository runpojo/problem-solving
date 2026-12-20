import java.util.*;

class Solution {
    
    private int[] parents;
    
    public int solution(int n, int[][] costs) {
        Arrays.sort(costs, (o1, o2) -> {
            return o1[2] - o2[2];
        });
        
        parents = new int[n + 1];
        for (int i = 0; i < n + 1; i++) {
            parents[i] = i;
        }
        
        int answer = 0;
        int count = 0;
        
        for (int i = 0; i < costs.length; i++) {
            if (count == n - 1) {
                break;
            }
            
            int a = costs[i][0];
            int b = costs[i][1];
            int c = costs[i][2];
            
            if (union(a, b)) {
                count++;
                answer += c;
            }
        }
        
        return answer;
    }
    
    private boolean union(int a, int b) {
        int parentA = find(a);
        int parentB = find(b);
        
        if (parentA == parentB) {
            return false;
        }
        
        if (parentA < parentB) {
            parents[parentB] = parentA;
        } else {
            parents[parentA] = parentB;
        }
        return true;
    }
    
    private int find(int x) {
        if (parents[x] == x) {
            return x;
        }
        parents[x] = find(parents[x]);
        return parents[x];
    }
}